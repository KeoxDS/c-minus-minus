package ast;

public class VarRefNode implements ExpressionNode {
    private final String name;
    private final int line;

    public VarRefNode(String name, int line) {
        this.name = name;
        this.line = line;
    }

    public String getName() {
        return name;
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
        return "VarRef: " + name;
    }
}
