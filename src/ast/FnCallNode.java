package ast;

import java.util.List;

public class FnCallNode implements ExpressionNode, StatementNode {
    private final String name;
    private final List<ExpressionNode> arguments;
    private final int line;

    public FnCallNode(String name, List<ExpressionNode> arguments, int line) {
        this.name = name;
        this.arguments = List.copyOf(arguments);
        this.line = line;
    }

    public String getName() {
        return name;
    }

    public List<ExpressionNode> getArguments() {
        return arguments;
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
        return "FnCall: " + name + " (" + arguments.size() + " args)";
    }
}
