package ast;

public class ArrayAccessNode implements ExpressionNode {
    private final String name;
    private final ExpressionNode index;
    private final int line;

    public ArrayAccessNode(String name, ExpressionNode index, int line) {
        this.name = name;
        this.index = index;
        this.line = line;
    }

    public String getName() {
        return name;
    }

    public ExpressionNode getIndex() {
        return index;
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
        return "ArrayAccess: " + name + "[]";
    }
}
