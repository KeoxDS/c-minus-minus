package ast;

import java.util.List;

public class FnDeclNode implements DeclarationNode {
    private final DataType returnType;
    private final String name;
    private final List<VarDeclNode> parameters;
    private final BlockNode body;
    private final int line;

    public FnDeclNode(DataType returnType, String name, List<VarDeclNode> parameters, BlockNode body, int line) {
        this.returnType = returnType;
        this.name = name;
        this.parameters = List.copyOf(parameters);
        this.body = body;
        this.line = line;
    }

    public DataType getReturnType() {
        return returnType;
    }

    public String getName() {
        return name;
    }

    public List<VarDeclNode> getParameters() {
        return parameters;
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
        return "FnDecl: " + returnType + " " + name + " (" + parameters.size() + " params)";
    }
}
