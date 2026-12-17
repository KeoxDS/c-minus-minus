package generate;

import ast.*;
import semantic.Symbol;
import semantic.SymbolTable;
import semantic.VarSymbol;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * Generates 32-bit x86 (NASM syntax, cdecl calling convention) assembly from a validated C-- AST.
 */
public class X86CodeGenerator implements ASTVisitor<Void> {
    private final SymbolTable symbolTable = new SymbolTable();
    private final StringBuilder bssSection = new StringBuilder();
    private final StringBuilder dataSection = new StringBuilder();
    private final StringBuilder textSection = new StringBuilder();
    private final Map<String, String> stringLiterals = new LinkedHashMap<>();

    private int labelCounter = 0;
    private int stringCounter = 0;
    private int currentStackOffset = 0;
    private boolean inFunction = false;
    private String currentReturnLabel = "";
    private String finalAssembly = "";

    private boolean usesPrintf = false;
    private boolean usesScanf = false;
    private boolean usesFmtInt = false;
    private boolean usesFmtStr = false;

    public String generate(ProgramNode program) {
        if (program == null) {
            throw new IllegalArgumentException("Program AST must not be null.");
        }
        resetState();
        program.accept(this);
        finalAssembly = buildAssemblyDocument();
        return finalAssembly;
    }

    public String getAssemblyCode() {
        return finalAssembly;
    }

    private void resetState() {
        bssSection.setLength(0);
        dataSection.setLength(0);
        textSection.setLength(0);
        stringLiterals.clear();
        labelCounter = 0;
        stringCounter = 0;
        currentStackOffset = 0;
        inFunction = false;
        currentReturnLabel = "";
        finalAssembly = "";
        usesPrintf = false;
        usesScanf = false;
        usesFmtInt = false;
        usesFmtStr = false;
    }

    private String buildAssemblyDocument() {
        StringBuilder out = new StringBuilder();

        if (bssSection.length() > 0) {
            out.append("section .bss\n").append(bssSection).append("\n");
        }

        if (usesFmtInt || usesFmtStr || dataSection.length() > 0) {
            out.append("section .data\n");
            if (usesFmtInt) {
                out.append("    fmt_int: db \"%d\", 0\n");
            }
            if (usesFmtStr) {
                out.append("    fmt_str: db \"%s\", 0\n");
            }
            out.append(dataSection).append("\n");
        }

        out.append("section .text\n");
        out.append("    global main\n");
        if (usesPrintf) {
            out.append("    extern printf\n");
        }
        if (usesScanf) {
            out.append("    extern scanf\n");
        }
        out.append("\n").append(textSection);
        return out.toString();
    }

    private String newLabel(String prefix) {
        return prefix + "_" + (labelCounter++);
    }

    private void emit(String instruction) {
        textSection.append("    ").append(instruction).append("\n");
    }

    private void emitLabel(String label) {
        textSection.append(label).append(":\n");
    }

    private String functionLabel(String name) {
        return "main".equals(name) ? "main" : "_" + name;
    }

    private String globalLabel(String name) {
        return "g_" + name;
    }

    private String formatEbpOffset(int offset) {
        return offset >= 0 ? "[ebp+" + offset + "]" : "[ebp" + offset + "]";
    }

    private VarSymbol resolveVar(String name) {
        Symbol symbol = symbolTable.resolve(name);
        if (!(symbol instanceof VarSymbol varSymbol)) {
            throw new IllegalStateException("Expected variable symbol for '" + name + "', got: " + symbol);
        }
        return varSymbol;
    }

    private void emitLoadArrayBase(String register, VarSymbol arraySymbol) {
        if (arraySymbol.isGlobal()) {
            emit("mov " + register + ", " + globalLabel(arraySymbol.getName()));
        } else {
            emit("lea " + register + ", " + formatEbpOffset(arraySymbol.getOffset()));
        }
    }

    @Override
    public Void visit(ProgramNode node) {
        for (DeclarationNode decl : node.getDeclarations()) {
            decl.accept(this);
        }
        return null;
    }

    @Override
    public Void visit(VarDeclNode node) {
        if (!inFunction) {
            int wordCount = node.isArray() ? node.getArraySize() : 1;
            symbolTable.define(new VarSymbol(
                    node.getName(),
                    node.getType(),
                    node.getArraySize(),
                    node.getLine(),
                    true,
                    0
            ));
            bssSection.append("    ")
                    .append(globalLabel(node.getName()))
                    .append(": resd ")
                    .append(wordCount)
                    .append("\n");
        }
        return null;
    }

    @Override
    public Void visit(FnDeclNode node) {
        String label = functionLabel(node.getName());
        currentReturnLabel = newLabel(".L_ret_" + node.getName());
        inFunction = true;
        symbolTable.enterScope();

        emitLabel(label);
        emit("push ebp");
        emit("mov ebp, esp");

        int paramOffset = 8;
        for (VarDeclNode param : node.getParameters()) {
            symbolTable.define(new VarSymbol(
                    param.getName(),
                    param.getType(),
                    null,
                    param.getLine(),
                    false,
                    paramOffset
            ));
            paramOffset += 4;
        }

        currentStackOffset = 0;
        visitBlockInCurrentScope(node.getBody());

        emitLabel(currentReturnLabel);
        if ("main".equals(node.getName())) {
            emit("xor eax, eax");
        }
        emit("mov esp, ebp");
        emit("pop ebp");
        emit("ret");
        textSection.append("\n");

        symbolTable.exitScope();
        inFunction = false;
        return null;
    }

    @Override
    public Void visit(BlockNode node) {
        symbolTable.enterScope();
        visitBlockInCurrentScope(node);
        symbolTable.exitScope();
        return null;
    }

    private void visitBlockInCurrentScope(BlockNode node) {
        int savedStackOffset = currentStackOffset;
        int blockBytes = 0;

        for (VarDeclNode local : node.getDeclarations()) {
            int bytes = local.isArray() ? local.getArraySize() * 4 : 4;
            currentStackOffset -= bytes;
            blockBytes += bytes;
            symbolTable.define(new VarSymbol(
                    local.getName(),
                    local.getType(),
                    local.getArraySize(),
                    local.getLine(),
                    false,
                    currentStackOffset
            ));
        }

        if (blockBytes > 0) {
            emit("sub esp, " + blockBytes);
        }

        for (StatementNode stmt : node.getStatements()) {
            stmt.accept(this);
        }

        if (blockBytes > 0) {
            emit("add esp, " + blockBytes);
        }
        currentStackOffset = savedStackOffset;
    }

    @Override
    public Void visit(AssignNode node) {
        if (node.getTarget() instanceof ArrayAccessNode arrAccess) {
            arrAccess.getIndex().accept(this);
            emit("push eax");
            node.getValue().accept(this);
            emit("pop ecx");
            VarSymbol arraySymbol = resolveVar(arrAccess.getName());
            emitLoadArrayBase("ebx", arraySymbol);
            emit("mov [ebx + ecx*4], eax");
        } else if (node.getTarget() instanceof VarRefNode varRef) {
            node.getValue().accept(this);
            VarSymbol varSymbol = resolveVar(varRef.getName());
            if (varSymbol.isGlobal()) {
                emit("mov [" + globalLabel(varSymbol.getName()) + "], eax");
            } else {
                emit("mov " + formatEbpOffset(varSymbol.getOffset()) + ", eax");
            }
        }
        return null;
    }

    @Override
    public Void visit(ReadNode node) {
        usesScanf = true;
        usesFmtInt = true;

        if (node.getTarget() instanceof ArrayAccessNode arrAccess) {
            arrAccess.getIndex().accept(this);
            VarSymbol arraySymbol = resolveVar(arrAccess.getName());
            emitLoadArrayBase("ebx", arraySymbol);
            emit("lea eax, [ebx + eax*4]");
        } else if (node.getTarget() instanceof VarRefNode varRef) {
            VarSymbol varSymbol = resolveVar(varRef.getName());
            if (varSymbol.isGlobal()) {
                emit("mov eax, " + globalLabel(varSymbol.getName()));
            } else {
                emit("lea eax, " + formatEbpOffset(varSymbol.getOffset()));
            }
        }

        emit("push eax");
        emit("push fmt_int");
        emit("call scanf");
        emit("add esp, 8");
        return null;
    }

    @Override
    public Void visit(WriteNode node) {
        usesPrintf = true;
        node.getExpression().accept(this);

        if (node.getExpression() instanceof StringLiteralNode) {
            usesFmtStr = true;
            emit("push eax");
            emit("push fmt_str");
        } else {
            usesFmtInt = true;
            emit("push eax");
            emit("push fmt_int");
        }
        emit("call printf");
        emit("add esp, 8");
        return null;
    }

    @Override
    public Void visit(IfNode node) {
        node.getCondition().accept(this);
        emit("cmp eax, 0");

        if (node.getElseBlock() == null) {
            String endLabel = newLabel(".L_if_end");
            emit("je " + endLabel);
            node.getThenBlock().accept(this);
            emitLabel(endLabel);
        } else {
            String elseLabel = newLabel(".L_else");
            String endLabel = newLabel(".L_if_end");
            emit("je " + elseLabel);
            node.getThenBlock().accept(this);
            emit("jmp " + endLabel);
            emitLabel(elseLabel);
            node.getElseBlock().accept(this);
            emitLabel(endLabel);
        }
        return null;
    }

    @Override
    public Void visit(WhileNode node) {
        String startLabel = newLabel(".L_while_start");
        String endLabel = newLabel(".L_while_end");

        emitLabel(startLabel);
        node.getCondition().accept(this);
        emit("cmp eax, 0");
        emit("je " + endLabel);
        node.getBody().accept(this);
        emit("jmp " + startLabel);
        emitLabel(endLabel);
        return null;
    }

    @Override
    public Void visit(ReturnNode node) {
        if (node.getExpression() != null) {
            node.getExpression().accept(this);
        }
        emit("jmp " + currentReturnLabel);
        return null;
    }

    @Override
    public Void visit(FnCallNode node) {
        List<ExpressionNode> args = node.getArguments();
        for (int i = args.size() - 1; i >= 0; i--) {
            args.get(i).accept(this);
            emit("push eax");
        }
        emit("call " + functionLabel(node.getName()));
        if (!args.isEmpty()) {
            emit("add esp, " + (args.size() * 4));
        }
        return null;
    }

    @Override
    public Void visit(BinaryOpNode node) {
        BinaryOpNode.Operator op = node.getOperator();
        if (op == BinaryOpNode.Operator.AND) {
            emitShortCircuitAnd(node);
            return null;
        }
        if (op == BinaryOpNode.Operator.OR) {
            emitShortCircuitOr(node);
            return null;
        }

        node.getLeft().accept(this);
        emit("push eax");
        node.getRight().accept(this);
        emit("pop ebx");

        switch (op) {
            case ADD -> emit("add eax, ebx");
            case SUBTRACT -> {
                emit("sub ebx, eax");
                emit("mov eax, ebx");
            }
            case MULTIPLY -> emit("imul ebx");
            case DIVIDE -> {
                emit("xchg eax, ebx");
                emit("cdq");
                emit("idiv ebx");
            }
            case LESS -> emitComparison("setl");
            case LESS_EQUAL -> emitComparison("setle");
            case GREATER -> emitComparison("setg");
            case GREATER_EQUAL -> emitComparison("setge");
            case EQUAL -> emitComparison("sete");
            case NOT_EQUAL -> emitComparison("setne");
            default -> throw new IllegalStateException("Unexpected binary operator: " + op);
        }
        return null;
    }

    private void emitComparison(String setInstruction) {
        emit("cmp ebx, eax");
        emit(setInstruction + " al");
        emit("movzx eax, al");
    }

    private void emitShortCircuitAnd(BinaryOpNode node) {
        String falseLabel = newLabel(".L_and_false");
        String endLabel = newLabel(".L_and_end");

        node.getLeft().accept(this);
        emit("cmp eax, 0");
        emit("je " + falseLabel);

        node.getRight().accept(this);
        emit("cmp eax, 0");
        emit("setne al");
        emit("movzx eax, al");
        emit("jmp " + endLabel);

        emitLabel(falseLabel);
        emit("mov eax, 0");
        emitLabel(endLabel);
    }

    private void emitShortCircuitOr(BinaryOpNode node) {
        String trueLabel = newLabel(".L_or_true");
        String endLabel = newLabel(".L_or_end");

        node.getLeft().accept(this);
        emit("cmp eax, 0");
        emit("jne " + trueLabel);

        node.getRight().accept(this);
        emit("cmp eax, 0");
        emit("setne al");
        emit("movzx eax, al");
        emit("jmp " + endLabel);

        emitLabel(trueLabel);
        emit("mov eax, 1");
        emitLabel(endLabel);
    }

    @Override
    public Void visit(UnaryOpNode node) {
        node.getOperand().accept(this);
        switch (node.getOperator()) {
            case NEGATE -> emit("neg eax");
            case NOT -> {
                emit("cmp eax, 0");
                emit("sete al");
                emit("movzx eax, al");
            }
        }
        return null;
    }

    @Override
    public Void visit(ArrayAccessNode node) {
        node.getIndex().accept(this);
        VarSymbol arraySymbol = resolveVar(node.getName());
        emitLoadArrayBase("ebx", arraySymbol);
        emit("mov eax, [ebx + eax*4]");
        return null;
    }

    @Override
    public Void visit(VarRefNode node) {
        VarSymbol varSymbol = resolveVar(node.getName());
        if (varSymbol.isGlobal()) {
            emit("mov eax, [" + globalLabel(varSymbol.getName()) + "]");
        } else {
            emit("mov eax, " + formatEbpOffset(varSymbol.getOffset()));
        }
        return null;
    }

    @Override
    public Void visit(IntLiteralNode node) {
        emit("mov eax, " + node.getValue());
        return null;
    }

    @Override
    public Void visit(BoolLiteralNode node) {
        emit("mov eax, " + (node.getValue() ? 1 : 0));
        return null;
    }

    @Override
    public Void visit(StringLiteralNode node) {
        String label = registerStringLiteral(node.getValue());
        emit("mov eax, " + label);
        return null;
    }

    private String registerStringLiteral(String rawLiteral) {
        return stringLiterals.computeIfAbsent(rawLiteral, literal -> {
            String label = "str_" + (stringCounter++);
            dataSection.append("    ")
                    .append(label)
                    .append(": db ")
                    .append(formatNasmStringBytes(literal))
                    .append("\n");
            return label;
        });
    }

    private String formatNasmStringBytes(String rawLiteral) {
        String inner = rawLiteral.length() >= 2 && rawLiteral.startsWith("\"") && rawLiteral.endsWith("\"")
                ? rawLiteral.substring(1, rawLiteral.length() - 1)
                : rawLiteral;

        List<String> parts = new ArrayList<>();
        StringBuilder currentQuoted = new StringBuilder();

        for (int i = 0; i < inner.length(); i++) {
            char ch = inner.charAt(i);
            if (ch == '\\' && i + 1 < inner.length()) {
                if (currentQuoted.length() > 0) {
                    parts.add("\"" + currentQuoted + "\"");
                    currentQuoted.setLength(0);
                }
                char esc = inner.charAt(++i);
                switch (esc) {
                    case 'n' -> parts.add("10");
                    case 't' -> parts.add("9");
                    case '"' -> parts.add("34");
                    case '\'' -> parts.add("39");
                    case '\\' -> parts.add("92");
                    default -> currentQuoted.append(esc);
                }
            } else {
                currentQuoted.append(ch);
            }
        }

        if (currentQuoted.length() > 0) {
            parts.add("\"" + currentQuoted + "\"");
        }
        parts.add("0");
        return String.join(", ", parts);
    }
}
