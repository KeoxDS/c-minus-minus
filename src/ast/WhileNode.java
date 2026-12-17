package ast;

public class WhileNode implements StatementNode {
    private final ExpressionNode condition;
    private final BlockNode body;
    private final int line;

    public WhileNode(ExpressionNode condition, BlockNode body, int line) {
        this.condition = condition;
        this.body = body;
        this.line = line;
    }

    public ExpressionNode getCondition() {
        return condition;
    }

    public BlockNode getBody() {
        return body;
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
        return "While";
    }
}
