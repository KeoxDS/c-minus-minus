package ast;

public interface ASTNode {
    int getLine();
    <T> T accept(ASTVisitor<T> visitor);
}
