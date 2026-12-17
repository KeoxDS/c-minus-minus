package ast;

public class StringLiteralNode implements ExpressionNode {
    private final String value;
    private final int line;

    public StringLiteralNode(String value, int line) {
        this.value = value;
        this.line = line;
    }

    public String getValue() {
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
        return "StringLiteral: " + value;
    }
}
