package ast;

import java.util.List;

public class ProgramNode implements ASTNode {
    private final List<DeclarationNode> declarations;
    private final int line;

    public ProgramNode(List<DeclarationNode> declarations, int line) {
        this.declarations = List.copyOf(declarations);
        this.line = line;
    }

    public List<DeclarationNode> getDeclarations() {
        return declarations;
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
        return "Program (" + declarations.size() + " declarations)";
    }
}
