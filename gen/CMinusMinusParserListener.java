// Generated from C:/Users/keoxd/Desktop/school/an 4/TD/CMinusMinus/src/CMinusMinusParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeListener;

/**
 * This interface defines a complete listener for a parse tree produced by
 * {@link CMinusMinusParser}.
 */
public interface CMinusMinusParserListener extends ParseTreeListener {
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#program}.
	 * @param ctx the parse tree
	 */
	void enterProgram(CMinusMinusParser.ProgramContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#program}.
	 * @param ctx the parse tree
	 */
	void exitProgram(CMinusMinusParser.ProgramContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void enterVarDecl(CMinusMinusParser.VarDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#varDecl}.
	 * @param ctx the parse tree
	 */
	void exitVarDecl(CMinusMinusParser.VarDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#type}.
	 * @param ctx the parse tree
	 */
	void enterType(CMinusMinusParser.TypeContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#type}.
	 * @param ctx the parse tree
	 */
	void exitType(CMinusMinusParser.TypeContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#fnDecl}.
	 * @param ctx the parse tree
	 */
	void enterFnDecl(CMinusMinusParser.FnDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#fnDecl}.
	 * @param ctx the parse tree
	 */
	void exitFnDecl(CMinusMinusParser.FnDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#parameters}.
	 * @param ctx the parse tree
	 */
	void enterParameters(CMinusMinusParser.ParametersContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#parameters}.
	 * @param ctx the parse tree
	 */
	void exitParameters(CMinusMinusParser.ParametersContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#formalsList}.
	 * @param ctx the parse tree
	 */
	void enterFormalsList(CMinusMinusParser.FormalsListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#formalsList}.
	 * @param ctx the parse tree
	 */
	void exitFormalsList(CMinusMinusParser.FormalsListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#formalDecl}.
	 * @param ctx the parse tree
	 */
	void enterFormalDecl(CMinusMinusParser.FormalDeclContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#formalDecl}.
	 * @param ctx the parse tree
	 */
	void exitFormalDecl(CMinusMinusParser.FormalDeclContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#block}.
	 * @param ctx the parse tree
	 */
	void enterBlock(CMinusMinusParser.BlockContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#block}.
	 * @param ctx the parse tree
	 */
	void exitBlock(CMinusMinusParser.BlockContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#declList}.
	 * @param ctx the parse tree
	 */
	void enterDeclList(CMinusMinusParser.DeclListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#declList}.
	 * @param ctx the parse tree
	 */
	void exitDeclList(CMinusMinusParser.DeclListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#stmtList}.
	 * @param ctx the parse tree
	 */
	void enterStmtList(CMinusMinusParser.StmtListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#stmtList}.
	 * @param ctx the parse tree
	 */
	void exitStmtList(CMinusMinusParser.StmtListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#stmt}.
	 * @param ctx the parse tree
	 */
	void enterStmt(CMinusMinusParser.StmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#stmt}.
	 * @param ctx the parse tree
	 */
	void exitStmt(CMinusMinusParser.StmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#exp}.
	 * @param ctx the parse tree
	 */
	void enterExp(CMinusMinusParser.ExpContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#exp}.
	 * @param ctx the parse tree
	 */
	void exitExp(CMinusMinusParser.ExpContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#atom}.
	 * @param ctx the parse tree
	 */
	void enterAtom(CMinusMinusParser.AtomContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#atom}.
	 * @param ctx the parse tree
	 */
	void exitAtom(CMinusMinusParser.AtomContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#fnCallExpr}.
	 * @param ctx the parse tree
	 */
	void enterFnCallExpr(CMinusMinusParser.FnCallExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#fnCallExpr}.
	 * @param ctx the parse tree
	 */
	void exitFnCallExpr(CMinusMinusParser.FnCallExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#fnCallStmt}.
	 * @param ctx the parse tree
	 */
	void enterFnCallStmt(CMinusMinusParser.FnCallStmtContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#fnCallStmt}.
	 * @param ctx the parse tree
	 */
	void exitFnCallStmt(CMinusMinusParser.FnCallStmtContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#actualList}.
	 * @param ctx the parse tree
	 */
	void enterActualList(CMinusMinusParser.ActualListContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#actualList}.
	 * @param ctx the parse tree
	 */
	void exitActualList(CMinusMinusParser.ActualListContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#subscriptExpr}.
	 * @param ctx the parse tree
	 */
	void enterSubscriptExpr(CMinusMinusParser.SubscriptExprContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#subscriptExpr}.
	 * @param ctx the parse tree
	 */
	void exitSubscriptExpr(CMinusMinusParser.SubscriptExprContext ctx);
	/**
	 * Enter a parse tree produced by {@link CMinusMinusParser#id}.
	 * @param ctx the parse tree
	 */
	void enterId(CMinusMinusParser.IdContext ctx);
	/**
	 * Exit a parse tree produced by {@link CMinusMinusParser#id}.
	 * @param ctx the parse tree
	 */
	void exitId(CMinusMinusParser.IdContext ctx);
}