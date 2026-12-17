package ast;

public class AssignNode implements StatementNode {
    private final ExpressionNode target;
    private final ExpressionNode value;
    private final int line;

    public AssignNode(ExpressionNode target, ExpressionNode value, int line) {
        this.target = target;
        this.value = value;
        this.line = line;
    }

    public ExpressionNode getTarget() {
        return target;
    }

    public ExpressionNode getValue() {
        return value;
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
        return "Assign";
    }
}
