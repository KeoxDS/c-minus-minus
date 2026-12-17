import org.antlr.v4.runtime.ParserRuleContext;

/**
 * Custom parse-tree visitor for C-- that prints trace messages whenever
 * a grammar rule node is processed, while continuing traversal via {@link #visitChildren}.
 */
public class CMinusMinusPrintVisitor extends CMinusMinusParserBaseVisitor<Void> {
    private int indent = 0;

    private void log(String message, ParserRuleContext ctx) {
        String lineInfo = ctx.getStart() != null ? " (line " + ctx.getStart().getLine() + ")" : "";
        System.out.println("  ".repeat(indent) + "[Visitor] " + message + lineInfo);
    }

    private Void visitWithIndent(String message, ParserRuleContext ctx) {
        log(message, ctx);
        indent++;
        try {
            return visitChildren(ctx);
        } finally {
            indent--;
        }
    }

    @Override
    public Void visitProgram(CMinusMinusParser.ProgramContext ctx) {
        String summary = "Processing Program (" + ctx.varDecl().size()
                + " global var(s), " + ctx.fnDecl().size() + " function(s))";
        return visitWithIndent(summary, ctx);
    }

    @Override
    public Void visitVarDecl(CMinusMinusParser.VarDeclContext ctx) {
        String kind = ctx.LBRACKET() != null
                ? "array[" + ctx.INTLITERAL().getText() + "]"
                : "scalar";
        return visitWithIndent(
                "Processing VarDecl (" + kind + "): " + ctx.type().getText() + " " + ctx.id().getText(),
                ctx
        );
    }

    @Override
    public Void visitType(CMinusMinusParser.TypeContext ctx) {
        return visitWithIndent("Processing Type: " + ctx.getText(), ctx);
    }

    @Override
    public Void visitFnDecl(CMinusMinusParser.FnDeclContext ctx) {
        return visitWithIndent(
                "Processing FnDecl: " + ctx.type().getText() + " " + ctx.id().getText(),
                ctx
        );
    }

    @Override
    public Void visitParameters(CMinusMinusParser.ParametersContext ctx) {
        String kind = ctx.formalsList() != null ? "with parameters" : "empty ()";
        return visitWithIndent("Processing Parameters (" + kind + ")", ctx);
    }

    @Override
    public Void visitFormalsList(CMinusMinusParser.FormalsListContext ctx) {
        return visitWithIndent(
                "Processing FormalsList (" + ctx.formalDecl().size() + " parameter(s))",
                ctx
        );
    }

    @Override
    public Void visitFormalDecl(CMinusMinusParser.FormalDeclContext ctx) {
        return visitWithIndent(
                "Processing FormalDecl: " + ctx.type().getText() + " " + ctx.id().getText(),
                ctx
        );
    }

    @Override
    public Void visitBlock(CMinusMinusParser.BlockContext ctx) {
        return visitWithIndent("Processing Block", ctx);
    }

    @Override
    public Void visitDeclList(CMinusMinusParser.DeclListContext ctx) {
        return visitWithIndent(
                "Processing DeclList (" + ctx.varDecl().size() + " declaration(s))",
                ctx
        );
    }

    @Override
    public Void visitStmtList(CMinusMinusParser.StmtListContext ctx) {
        return visitWithIndent(
                "Processing StmtList (" + ctx.stmt().size() + " statement(s))",
                ctx
        );
    }

    @Override
    public Void visitStmt(CMinusMinusParser.StmtContext ctx) {
        return visitWithIndent("Processing Stmt (" + describeStmtKind(ctx) + ")", ctx);
    }

    @Override
    public Void visitExp(CMinusMinusParser.ExpContext ctx) {
        return visitWithIndent("Processing Exp (" + describeExpKind(ctx) + "): " + ctx.getText(), ctx);
    }

    @Override
    public Void visitAtom(CMinusMinusParser.AtomContext ctx) {
        return visitWithIndent("Processing Atom (" + describeAtomKind(ctx) + "): " + ctx.getText(), ctx);
    }

    @Override
    public Void visitFnCallExpr(CMinusMinusParser.FnCallExprContext ctx) {
        return visitWithIndent("Processing FnCallExpr: " + ctx.id().getText() + "(...)", ctx);
    }

    @Override
    public Void visitFnCallStmt(CMinusMinusParser.FnCallStmtContext ctx) {
        return visitWithIndent("Processing FnCallStmt: " + ctx.id().getText() + "(...)", ctx);
    }

    @Override
    public Void visitActualList(CMinusMinusParser.ActualListContext ctx) {
        return visitWithIndent(
                "Processing ActualList (" + ctx.exp().size() + " argument(s))",
                ctx
        );
    }

    @Override
    public Void visitSubscriptExpr(CMinusMinusParser.SubscriptExprContext ctx) {
        return visitWithIndent("Processing SubscriptExpr: " + ctx.id().getText() + "[...]", ctx);
    }

    @Override
    public Void visitId(CMinusMinusParser.IdContext ctx) {
        return visitWithIndent("Processing Id: " + ctx.ID().getText(), ctx);
    }

    private String describeStmtKind(CMinusMinusParser.StmtContext ctx) {
        if (ctx.CIN() != null) {
            return ctx.LBRACKET() != null ? "cin array element" : "cin";
        }
        if (ctx.COUT() != null) return "cout";
        if (ctx.ASSIGN() != null) {
            return ctx.subscriptExpr() != null ? "array assignment" : "assignment";
        }
        if (ctx.IF() != null) {
            return ctx.ELSE() != null ? "if-else" : "if";
        }
        if (ctx.WHILE() != null) return "while";
        if (ctx.RETURN() != null) {
            return ctx.exp() != null ? "return value" : "return void";
        }
        return "fnCallStmt";
    }

    private String describeExpKind(CMinusMinusParser.ExpContext ctx) {
        if (ctx.NOT() != null) return "unary !";
        if (ctx.MINUS() != null && ctx.exp().size() == 1) return "unary -";
        if (ctx.exp().size() == 2 && ctx.getChildCount() >= 3) {
            return "binary " + ctx.getChild(1).getText();
        }
        return "atom";
    }

    private String describeAtomKind(CMinusMinusParser.AtomContext ctx) {
        if (ctx.INTLITERAL() != null) return "int literal";
        if (ctx.STRINGLITERAL() != null) return "string literal";
        if (ctx.TRUE() != null || ctx.FALSE() != null) return "bool literal";
        if (ctx.LPAREN() != null) return "parenthesized exp";
        if (ctx.fnCallExpr() != null) return "fnCallExpr";
        if (ctx.subscriptExpr() != null) return "subscriptExpr";
        return "id";
    }
}
