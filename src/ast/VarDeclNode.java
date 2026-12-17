package ast;

public class VarDeclNode implements DeclarationNode {
    private final DataType type;
    private final String name;
    private final Integer arraySize;
    private final int line;

    public VarDeclNode(DataType type, String name, Integer arraySize, int line) {
        this.type = type;
        this.name = name;
        this.arraySize = arraySize;
        this.line = line;
    }

    public DataType getType() {
        return type;
    }

    public String getName() {
        return name;
    }

    public Integer getArraySize() {
        return arraySize;
    }

    public boolean isArray() {
        return arraySize != null;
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
        if (isArray()) {
            return "VarDecl: " + type + " " + name + "[" + arraySize + "]";
        }
        return "VarDecl: " + type + " " + name;
    }
}
