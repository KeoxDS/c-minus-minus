package ast;

public class IntLiteralNode implements ExpressionNode {
    private final int value;
    private final int line;

    public IntLiteralNode(int value, int line) {
        this.value = value;
        this.line = line;
    }

    public int getValue() {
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
        return "IntLiteral: " + value;
    }
}
