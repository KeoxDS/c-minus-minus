package ast;

import java.util.List;

public class BlockNode implements StatementNode {
    private final List<VarDeclNode> declarations;
    private final List<StatementNode> statements;
    private final int line;

    public BlockNode(List<VarDeclNode> declarations, List<StatementNode> statements, int line) {
        this.declarations = List.copyOf(declarations);
        this.statements = List.copyOf(statements);
        this.line = line;
    }

    public List<VarDeclNode> getDeclarations() {
        return declarations;
    }

    public List<StatementNode> getStatements() {
        return statements;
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
        return "Block (" + declarations.size() + " locals, " + statements.size() + " statements)";
    }
}
