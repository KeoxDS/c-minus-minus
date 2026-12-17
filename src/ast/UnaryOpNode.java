package ast;

public class UnaryOpNode implements ExpressionNode {
    public enum Operator {
        NOT("!"),
        NEGATE("-");

        private final String symbol;

        Operator(String symbol) {
            this.symbol = symbol;
        }

        public String getSymbol() {
            return symbol;
        }
    }

    private final Operator operator;
    private final ExpressionNode operand;
    private final int line;

    public UnaryOpNode(Operator operator, ExpressionNode operand, int line) {
        this.operator = operator;
        this.operand = operand;
        this.line = line;
    }

    public Operator getOperator() {
        return operator;
    }

    public ExpressionNode getOperand() {
        return operand;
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
        return "UnaryOp: " + operator.getSymbol();
    }
}
