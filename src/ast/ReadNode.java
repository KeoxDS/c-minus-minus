package ast;

public class ReadNode implements StatementNode {
    private final ExpressionNode target;
    private final int line;

    public ReadNode(ExpressionNode target, int line) {
        this.target = target;
        this.line = line;
    }

    public ExpressionNode getTarget() {
        return target;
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
        return "Read (cin)";
    }
}
