package ast;

public interface ASTVisitor<T> {
    T visit(ProgramNode node);
    T visit(VarDeclNode node);
    T visit(FnDeclNode node);
    T visit(BlockNode node);
    T visit(AssignNode node);
    T visit(ReadNode node);
    T visit(WriteNode node);
    T visit(IfNode node);
    T visit(WhileNode node);
    T visit(ReturnNode node);
    T visit(FnCallNode node);
    T visit(BinaryOpNode node);
    T visit(UnaryOpNode node);
    T visit(ArrayAccessNode node);
    T visit(VarRefNode node);
    T visit(IntLiteralNode node);
    T visit(BoolLiteralNode node);
    T visit(StringLiteralNode node);
}
