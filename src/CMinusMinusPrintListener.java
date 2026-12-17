import org.antlr.v4.runtime.ParserRuleContext;

/**
 * Custom parse-tree listener for C-- that prints enter/exit trace messages
 * as {@link org.antlr.v4.runtime.tree.ParseTreeWalker} walks the parse tree.
 */
public class CMinusMinusPrintListener extends CMinusMinusParserBaseListener {
    private int indent = 0;

    private void logEnter(String message, ParserRuleContext ctx) {
        String lineInfo = ctx.getStart() != null ? " (line " + ctx.getStart().getLine() + ")" : "";
        System.out.println("  ".repeat(indent) + "[Listener -> Enter] " + message + lineInfo);
        indent++;
    }

    private void logExit(String message) {
        indent = Math.max(0, indent - 1);
        System.out.println("  ".repeat(indent) + "[Listener <- Exit] " + message);
    }

    @Override
    public void enterProgram(CMinusMinusParser.ProgramContext ctx) {
        logEnter("Program", ctx);
    }

    @Override
    public void exitProgram(CMinusMinusParser.ProgramContext ctx) {
        logExit("Program");
    }

    @Override
    public void enterVarDecl(CMinusMinusParser.VarDeclContext ctx) {
        logEnter("VarDecl: " + ctx.type().getText() + " " + ctx.id().getText(), ctx);
    }

    @Override
    public void exitVarDecl(CMinusMinusParser.VarDeclContext ctx) {
        logExit("VarDecl: " + ctx.id().getText());
    }

    @Override
    public void enterType(CMinusMinusParser.TypeContext ctx) {
        logEnter("Type: " + ctx.getText(), ctx);
    }

    @Override
    public void exitType(CMinusMinusParser.TypeContext ctx) {
        logExit("Type: " + ctx.getText());
    }

    @Override
    public void enterFnDecl(CMinusMinusParser.FnDeclContext ctx) {
        logEnter("FnDecl: " + ctx.type().getText() + " " + ctx.id().getText(), ctx);
    }

    @Override
    public void exitFnDecl(CMinusMinusParser.FnDeclContext ctx) {
        logExit("FnDecl: " + ctx.id().getText());
    }

    @Override
    public void enterParameters(CMinusMinusParser.ParametersContext ctx) {
        logEnter("Parameters", ctx);
    }

    @Override
    public void exitParameters(CMinusMinusParser.ParametersContext ctx) {
        logExit("Parameters");
    }

    @Override
    public void enterFormalsList(CMinusMinusParser.FormalsListContext ctx) {
        logEnter("FormalsList", ctx);
    }

    @Override
    public void exitFormalsList(CMinusMinusParser.FormalsListContext ctx) {
        logExit("FormalsList");
    }

    @Override
    public void enterFormalDecl(CMinusMinusParser.FormalDeclContext ctx) {
        logEnter("FormalDecl: " + ctx.type().getText() + " " + ctx.id().getText(), ctx);
    }

    @Override
    public void exitFormalDecl(CMinusMinusParser.FormalDeclContext ctx) {
        logExit("FormalDecl: " + ctx.id().getText());
    }

    @Override
    public void enterBlock(CMinusMinusParser.BlockContext ctx) {
        logEnter("Block", ctx);
    }

    @Override
    public void exitBlock(CMinusMinusParser.BlockContext ctx) {
        logExit("Block");
    }

    @Override
    public void enterDeclList(CMinusMinusParser.DeclListContext ctx) {
        logEnter("DeclList", ctx);
    }

    @Override
    public void exitDeclList(CMinusMinusParser.DeclListContext ctx) {
        logExit("DeclList");
    }

    @Override
    public void enterStmtList(CMinusMinusParser.StmtListContext ctx) {
        logEnter("StmtList", ctx);
    }

    @Override
    public void exitStmtList(CMinusMinusParser.StmtListContext ctx) {
        logExit("StmtList");
    }

    @Override
    public void enterStmt(CMinusMinusParser.StmtContext ctx) {
        logEnter("Stmt", ctx);
    }

    @Override
    public void exitStmt(CMinusMinusParser.StmtContext ctx) {
        logExit("Stmt");
    }

    @Override
    public void enterExp(CMinusMinusParser.ExpContext ctx) {
        logEnter("Exp: " + ctx.getText(), ctx);
    }

    @Override
    public void exitExp(CMinusMinusParser.ExpContext ctx) {
        logExit("Exp: " + ctx.getText());
    }

    @Override
    public void enterAtom(CMinusMinusParser.AtomContext ctx) {
        logEnter("Atom: " + ctx.getText(), ctx);
    }

    @Override
    public void exitAtom(CMinusMinusParser.AtomContext ctx) {
        logExit("Atom: " + ctx.getText());
    }

    @Override
    public void enterFnCallExpr(CMinusMinusParser.FnCallExprContext ctx) {
        logEnter("FnCallExpr: " + ctx.id().getText(), ctx);
    }

    @Override
    public void exitFnCallExpr(CMinusMinusParser.FnCallExprContext ctx) {
        logExit("FnCallExpr: " + ctx.id().getText());
    }

    @Override
    public void enterFnCallStmt(CMinusMinusParser.FnCallStmtContext ctx) {
        logEnter("FnCallStmt: " + ctx.id().getText(), ctx);
    }

    @Override
    public void exitFnCallStmt(CMinusMinusParser.FnCallStmtContext ctx) {
        logExit("FnCallStmt: " + ctx.id().getText());
    }

    @Override
    public void enterActualList(CMinusMinusParser.ActualListContext ctx) {
        logEnter("ActualList", ctx);
    }

    @Override
    public void exitActualList(CMinusMinusParser.ActualListContext ctx) {
        logExit("ActualList");
    }

    @Override
    public void enterSubscriptExpr(CMinusMinusParser.SubscriptExprContext ctx) {
        logEnter("SubscriptExpr: " + ctx.id().getText(), ctx);
    }

    @Override
    public void exitSubscriptExpr(CMinusMinusParser.SubscriptExprContext ctx) {
        logExit("SubscriptExpr: " + ctx.id().getText());
    }

    @Override
    public void enterId(CMinusMinusParser.IdContext ctx) {
        logEnter("Id: " + ctx.ID().getText(), ctx);
    }

    @Override
    public void exitId(CMinusMinusParser.IdContext ctx) {
        logExit("Id: " + ctx.ID().getText());
    }
}
