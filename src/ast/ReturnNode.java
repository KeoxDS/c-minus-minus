package ast;

public class ReturnNode implements StatementNode {
    private final ExpressionNode expression;
    private final int line;

    public ReturnNode(ExpressionNode expression, int line) {
        this.expression = expression;
        this.line = line;
    }

    public ExpressionNode getExpression() {
        return expression;
    }

    @Override
    public int getLine() {
        return line;
    }

    @Override
    public <T> T accept(ASTVisitor<T> visitor) {
        return visitor.visit(this);
    }

    @Override
    public String toString() {
        return expression != null ? "Return" : "Return (void)";
    }
}
