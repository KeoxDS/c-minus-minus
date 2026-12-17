package semantic;

import ast.*;

import java.util.ArrayList;
import java.util.List;

/**
 * Performs semantic analysis (scope resolution, declaration checks, and type checking)
 * over the C-- AST via {@link ASTVisitor}.
 */
public class SemanticAnalyzer implements ASTVisitor<DataType> {
    private final SymbolTable symbolTable = new SymbolTable();
    private final List<SemanticError> errors = new ArrayList<>();
    private DataType currentReturnType = DataType.VOID;

    /**
     * Runs semantic analysis on the given program AST and returns all detected errors.
     */
    public List<SemanticError> analyze(ProgramNode program) {
        errors.clear();
        if (program != null) {
            program.accept(this);
        }
        return List.copyOf(errors);
    }

    public List<SemanticError> getErrors() {
        return List.copyOf(errors);
    }

    private void reportError(int line, String message) {
        errors.add(new SemanticError(line, message));
    }

    private String formatType(DataType type) {
        return type.name().toLowerCase();
    }

    @Override
    public DataType visit(ProgramNode node) {
        for (DeclarationNode decl : node.getDeclarations()) {
            decl.accept(this);
        }
        verifyMainEntryPoint(node.getLine());
        return DataType.VOID;
    }

    private void verifyMainEntryPoint(int programLine) {
        Symbol mainSymbol = symbolTable.resolve("main");
        if (mainSymbol == null) {
            reportError(programLine, "Program must define a 'void main()' function");
            return;
        }
        if (!(mainSymbol instanceof FnSymbol mainFn)
                || mainFn.getReturnType() != DataType.VOID
                || !mainFn.getParameters().isEmpty()) {
            reportError(mainSymbol.getLine(), "'main' must be a function with signature 'void main()'");
        }
    }

    @Override
    public DataType visit(VarDeclNode node) {
        DataType declaredType = node.getType();
        if (declaredType == DataType.VOID) {
            reportError(node.getLine(), "Variable '" + node.getName() + "' cannot have type 'void'");
            declaredType = DataType.ERROR;
        }
        if (node.isArray() && node.getArraySize() <= 0) {
            reportError(node.getLine(), "Array '" + node.getName() + "' must have a positive size");
        }

        VarSymbol symbol = new VarSymbol(node.getName(), declaredType, node.getArraySize(), node.getLine());
        if (!symbolTable.define(symbol)) {
            reportError(node.getLine(), "Duplicate declaration of identifier '" + node.getName() + "' in the same scope");
        }
        return declaredType;
    }

    @Override
    public DataType visit(FnDeclNode node) {
        List<VarSymbol> paramSymbols = new ArrayList<>();
        for (VarDeclNode param : node.getParameters()) {
            DataType paramType = param.getType();
            if (paramType == DataType.VOID) {
                reportError(param.getLine(), "Parameter '" + param.getName() + "' cannot have type 'void'");
                paramType = DataType.ERROR;
            }
            paramSymbols.add(new VarSymbol(param.getName(), paramType, null, param.getLine()));
        }

        FnSymbol fnSymbol = new FnSymbol(node.getName(), node.getReturnType(), paramSymbols, node.getLine());
        if (!symbolTable.define(fnSymbol)) {
            reportError(node.getLine(), "Duplicate declaration of identifier '" + node.getName() + "' in the same scope");
        }

        symbolTable.enterScope();
        for (VarSymbol paramSymbol : paramSymbols) {
            if (!symbolTable.define(paramSymbol)) {
                reportError(paramSymbol.getLine(), "Duplicate parameter name '" + paramSymbol.getName() + "'");
            }
        }

        DataType previousReturnType = currentReturnType;
        currentReturnType = node.getReturnType();
        visitBlockInCurrentScope(node.getBody());

        if (node.getReturnType() != DataType.VOID && !definitelyReturns(node.getBody())) {
            reportError(node.getLine(), "Non-void function '" + node.getName() + "' must return a value on all control paths");
        }

        currentReturnType = previousReturnType;
        symbolTable.exitScope();
        return node.getReturnType();
    }

    @Override
    public DataType visit(BlockNode node) {
        symbolTable.enterScope();
        visitBlockInCurrentScope(node);
        symbolTable.exitScope();
        return DataType.VOID;
    }

    private void visitBlockInCurrentScope(BlockNode node) {
        for (VarDeclNode decl : node.getDeclarations()) {
            decl.accept(this);
        }
        for (StatementNode stmt : node.getStatements()) {
            stmt.accept(this);
        }
    }

    private boolean definitelyReturns(StatementNode stmt) {
        if (stmt instanceof ReturnNode) {
            return true;
        }
        if (stmt instanceof BlockNode block) {
            for (StatementNode inner : block.getStatements()) {
                if (definitelyReturns(inner)) {
                    return true;
                }
            }
            return false;
        }
        if (stmt instanceof IfNode ifNode) {
            return ifNode.getElseBlock() != null
                    && definitelyReturns(ifNode.getThenBlock())
                    && definitelyReturns(ifNode.getElseBlock());
        }
        return false;
    }

    @Override
    public DataType visit(AssignNode node) {
        DataType targetType = node.getTarget().accept(this);
        DataType valueType = node.getValue().accept(this);
        if (targetType == DataType.ERROR || valueType == DataType.ERROR) {
            return DataType.VOID;
        }
        if (valueType == DataType.VOID || valueType == DataType.STRING) {
            reportError(node.getLine(), "Cannot assign value of type '" + formatType(valueType)
                    + "' to '" + formatType(targetType) + "'");
            return DataType.VOID;
        }
        if (targetType != valueType) {
            reportError(node.getLine(), "Type mismatch in assignment: cannot assign '"
                    + formatType(valueType) + "' to '" + formatType(targetType) + "'");
        }
        return DataType.VOID;
    }

    @Override
    public DataType visit(ReadNode node) {
        DataType targetType = node.getTarget().accept(this);
        if (targetType != DataType.ERROR && targetType != DataType.INT && targetType != DataType.BOOL) {
            reportError(node.getLine(), "Cannot read into target of type '" + formatType(targetType) + "'");
        }
        return DataType.VOID;
    }

    @Override
    public DataType visit(WriteNode node) {
        DataType exprType = node.getExpression().accept(this);
        if (exprType != DataType.ERROR
                && exprType != DataType.INT
                && exprType != DataType.BOOL
                && exprType != DataType.STRING) {
            reportError(node.getLine(), "Cannot write expression of type '" + formatType(exprType) + "'");
        }
        return DataType.VOID;
    }

    @Override
    public DataType visit(IfNode node) {
        DataType condType = node.getCondition().accept(this);
        if (condType != DataType.ERROR && condType != DataType.BOOL) {
            reportError(node.getCondition().getLine(),
                    "'if' condition must have type 'bool', found '" + formatType(condType) + "'");
        }
        node.getThenBlock().accept(this);
        if (node.getElseBlock() != null) {
            node.getElseBlock().accept(this);
        }
        return DataType.VOID;
    }

    @Override
    public DataType visit(WhileNode node) {
        DataType condType = node.getCondition().accept(this);
        if (condType != DataType.ERROR && condType != DataType.BOOL) {
            reportError(node.getCondition().getLine(),
                    "'while' condition must have type 'bool', found '" + formatType(condType) + "'");
        }
        node.getBody().accept(this);
        return DataType.VOID;
    }

    @Override
    public DataType visit(ReturnNode node) {
        if (node.getExpression() == null) {
            if (currentReturnType != DataType.VOID && currentReturnType != DataType.ERROR) {
                reportError(node.getLine(),
                        "Missing return value in function returning '" + formatType(currentReturnType) + "'");
            }
            return DataType.VOID;
        }

        DataType exprType = node.getExpression().accept(this);
        if (currentReturnType == DataType.VOID) {
            reportError(node.getLine(), "Void function cannot return a value");
        } else if (exprType != DataType.ERROR && currentReturnType != DataType.ERROR && exprType != currentReturnType) {
            reportError(node.getLine(), "Return type mismatch: expected '"
                    + formatType(currentReturnType) + "', found '" + formatType(exprType) + "'");
        }
        return DataType.VOID;
    }

    @Override
    public DataType visit(FnCallNode node) {
        List<DataType> argTypes = new ArrayList<>();
        for (ExpressionNode arg : node.getArguments()) {
            argTypes.add(arg.accept(this));
        }

        Symbol symbol = symbolTable.resolve(node.getName());
        if (symbol == null) {
            reportError(node.getLine(), "Undeclared function '" + node.getName() + "'");
            return DataType.ERROR;
        }
        if (!(symbol instanceof FnSymbol fnSymbol)) {
            reportError(node.getLine(), "'" + node.getName() + "' is not a function");
            return DataType.ERROR;
        }

        List<VarSymbol> expectedParams = fnSymbol.getParameters();
        if (argTypes.size() != expectedParams.size()) {
            reportError(node.getLine(), "Function '" + node.getName() + "' expects "
                    + expectedParams.size() + " argument(s), got " + argTypes.size());
            return fnSymbol.getReturnType();
        }

        for (int i = 0; i < argTypes.size(); i++) {
            DataType actual = argTypes.get(i);
            DataType expected = expectedParams.get(i).getType();
            if (actual != DataType.ERROR && expected != DataType.ERROR && actual != expected) {
                reportError(node.getArguments().get(i).getLine(),
                        "Argument " + (i + 1) + " of '" + node.getName() + "' expects '"
                                + formatType(expected) + "', found '" + formatType(actual) + "'");
            }
        }
        return fnSymbol.getReturnType();
    }

    @Override
    public DataType visit(BinaryOpNode node) {
        DataType left = node.getLeft().accept(this);
        DataType right = node.getRight().accept(this);
        if (left == DataType.ERROR || right == DataType.ERROR) {
            return DataType.ERROR;
        }

        BinaryOpNode.Operator op = node.getOperator();
        return switch (op) {
            case ADD, SUBTRACT, MULTIPLY, DIVIDE -> checkBinaryOperands(node, left, right, DataType.INT, DataType.INT);
            case LESS, GREATER, LESS_EQUAL, GREATER_EQUAL -> checkBinaryOperands(node, left, right, DataType.INT, DataType.BOOL);
            case AND, OR -> checkBinaryOperands(node, left, right, DataType.BOOL, DataType.BOOL);
            case EQUAL, NOT_EQUAL -> checkEqualityOperands(node, left, right);
        };
    }

    private DataType checkBinaryOperands(
            BinaryOpNode node,
            DataType left,
            DataType right,
            DataType expectedOperandType,
            DataType resultType
    ) {
        if (left != expectedOperandType || right != expectedOperandType) {
            reportError(node.getLine(), "Operator '" + node.getOperator().getSymbol()
                    + "' requires '" + formatType(expectedOperandType) + "' operands, found '"
                    + formatType(left) + "' and '" + formatType(right) + "'");
            return DataType.ERROR;
        }
        return resultType;
    }

    private DataType checkEqualityOperands(BinaryOpNode node, DataType left, DataType right) {
        boolean comparable = (left == DataType.INT || left == DataType.BOOL) && left == right;
        if (!comparable) {
            reportError(node.getLine(), "Operator '" + node.getOperator().getSymbol()
                    + "' cannot compare '" + formatType(left) + "' and '" + formatType(right) + "'");
            return DataType.ERROR;
        }
        return DataType.BOOL;
    }

    @Override
    public DataType visit(UnaryOpNode node) {
        DataType operand = node.getOperand().accept(this);
        if (operand == DataType.ERROR) {
            return DataType.ERROR;
        }
        return switch (node.getOperator()) {
            case NOT -> {
                if (operand != DataType.BOOL) {
                    reportError(node.getLine(), "Operator '!' requires 'bool' operand, found '" + formatType(operand) + "'");
                    yield DataType.ERROR;
                }
                yield DataType.BOOL;
            }
            case NEGATE -> {
                if (operand != DataType.INT) {
                    reportError(node.getLine(), "Unary '-' requires 'int' operand, found '" + formatType(operand) + "'");
                    yield DataType.ERROR;
                }
                yield DataType.INT;
            }
        };
    }

    @Override
    public DataType visit(ArrayAccessNode node) {
        DataType indexType = node.getIndex().accept(this);
        if (indexType != DataType.ERROR && indexType != DataType.INT) {
            reportError(node.getIndex().getLine(), "Array index for '" + node.getName()
                    + "' must have type 'int', found '" + formatType(indexType) + "'");
        }

        Symbol symbol = symbolTable.resolve(node.getName());
        if (symbol == null) {
            reportError(node.getLine(), "Undeclared array '" + node.getName() + "'");
            return DataType.ERROR;
        }
        if (!(symbol instanceof VarSymbol varSymbol) || !varSymbol.isArray()) {
            reportError(node.getLine(), "'" + node.getName() + "' is not an array");
            return DataType.ERROR;
        }
        return varSymbol.getType();
    }

    @Override
    public DataType visit(VarRefNode node) {
        Symbol symbol = symbolTable.resolve(node.getName());
        if (symbol == null) {
            reportError(node.getLine(), "Undeclared variable '" + node.getName() + "'");
            return DataType.ERROR;
        }
        if (symbol instanceof FnSymbol) {
            reportError(node.getLine(), "Function '" + node.getName() + "' used without calling it");
            return DataType.ERROR;
        }
        VarSymbol varSymbol = (VarSymbol) symbol;
        if (varSymbol.isArray()) {
            reportError(node.getLine(), "Array '" + node.getName() + "' used without index");
            return DataType.ERROR;
        }
        return varSymbol.getType();
    }

    @Override
    public DataType visit(IntLiteralNode node) {
        return DataType.INT;
    }

    @Override
    public DataType visit(BoolLiteralNode node) {
        return DataType.BOOL;
    }

    @Override
    public DataType visit(StringLiteralNode node) {
        return DataType.STRING;
    }
}
