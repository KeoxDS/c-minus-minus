package ast;

public class BoolLiteralNode implements ExpressionNode {
    private final boolean value;
    private final int line;

    public BoolLiteralNode(boolean value, int line) {
        this.value = value;
        this.line = line;
    }

    public boolean getValue() {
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
        return "BoolLiteral: " + value;
    }
}
