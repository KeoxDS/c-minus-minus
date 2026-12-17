package ast;

public class PrintVisitor implements ASTVisitor<Void> {
    private int indentLevel = 0;

    public void print(ProgramNode program) {
        if (program != null) {
            program.accept(this);
        }
    }

    private void printLine(Object node) {
        System.out.println("  ".repeat(indentLevel) + node);
    }

    @Override
    public Void visit(ProgramNode node) {
        printLine(node);
        indentLevel++;
        for (DeclarationNode decl : node.getDeclarations()) {
            decl.accept(this);
        }
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(VarDeclNode node) {
        printLine(node);
        return null;
    }

    @Override
    public Void visit(FnDeclNode node) {
        printLine(node);
        indentLevel++;
        for (VarDeclNode param : node.getParameters()) {
            param.accept(this);
        }
        node.getBody().accept(this);
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(BlockNode node) {
        printLine(node);
        indentLevel++;
        for (VarDeclNode decl : node.getDeclarations()) {
            decl.accept(this);
        }
        for (StatementNode stmt : node.getStatements()) {
            stmt.accept(this);
        }
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(AssignNode node) {
        printLine(node);
        indentLevel++;
        node.getTarget().accept(this);
        node.getValue().accept(this);
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(ReadNode node) {
        printLine(node);
        indentLevel++;
        node.getTarget().accept(this);
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(WriteNode node) {
        printLine(node);
        indentLevel++;
        node.getExpression().accept(this);
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(IfNode node) {
        printLine(node);
        indentLevel++;
        node.getCondition().accept(this);
        node.getThenBlock().accept(this);
        if (node.getElseBlock() != null) {
            node.getElseBlock().accept(this);
        }
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(WhileNode node) {
        printLine(node);
        indentLevel++;
        node.getCondition().accept(this);
        node.getBody().accept(this);
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(ReturnNode node) {
        printLine(node);
        if (node.getExpression() != null) {
            indentLevel++;
            node.getExpression().accept(this);
            indentLevel--;
        }
        return null;
    }

    @Override
    public Void visit(FnCallNode node) {
        printLine(node);
        indentLevel++;
        for (ExpressionNode arg : node.getArguments()) {
            arg.accept(this);
        }
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(BinaryOpNode node) {
        printLine(node);
        indentLevel++;
        node.getLeft().accept(this);
        node.getRight().accept(this);
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(UnaryOpNode node) {
        printLine(node);
        indentLevel++;
        node.getOperand().accept(this);
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(ArrayAccessNode node) {
        printLine(node);
        indentLevel++;
        node.getIndex().accept(this);
        indentLevel--;
        return null;
    }

    @Override
    public Void visit(VarRefNode node) {
        printLine(node);
        return null;
    }

    @Override
    public Void visit(IntLiteralNode node) {
        printLine(node);
        return null;
    }

    @Override
    public Void visit(BoolLiteralNode node) {
        printLine(node);
        return null;
    }

    @Override
    public Void visit(StringLiteralNode node) {
        printLine(node);
        return null;
    }
}
