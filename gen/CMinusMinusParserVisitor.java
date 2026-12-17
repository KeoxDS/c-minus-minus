// Generated from C:/Users/keoxd/Desktop/school/an 4/TD/CMinusMinus/src/CMinusMinusParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.tree.ParseTreeVisitor;

/**
 * This interface defines a complete generic visitor for a parse tree produced
 * by {@link CMinusMinusParser}.
 *
 * @param <T> The return type of the visit operation. Use {@link Void} for
 * operations with no return type.
 */
public interface CMinusMinusParserVisitor<T> extends ParseTreeVisitor<T> {
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#program}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitProgram(CMinusMinusParser.ProgramContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#varDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitVarDecl(CMinusMinusParser.VarDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#type}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitType(CMinusMinusParser.TypeContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#fnDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFnDecl(CMinusMinusParser.FnDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#parameters}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitParameters(CMinusMinusParser.ParametersContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#formalsList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormalsList(CMinusMinusParser.FormalsListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#formalDecl}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFormalDecl(CMinusMinusParser.FormalDeclContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#block}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitBlock(CMinusMinusParser.BlockContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#declList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitDeclList(CMinusMinusParser.DeclListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#stmtList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmtList(CMinusMinusParser.StmtListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#stmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitStmt(CMinusMinusParser.StmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#exp}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitExp(CMinusMinusParser.ExpContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#atom}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitAtom(CMinusMinusParser.AtomContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#fnCallExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFnCallExpr(CMinusMinusParser.FnCallExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#fnCallStmt}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitFnCallStmt(CMinusMinusParser.FnCallStmtContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#actualList}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitActualList(CMinusMinusParser.ActualListContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#subscriptExpr}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitSubscriptExpr(CMinusMinusParser.SubscriptExprContext ctx);
	/**
	 * Visit a parse tree produced by {@link CMinusMinusParser#id}.
	 * @param ctx the parse tree
	 * @return the visitor result
	 */
	T visitId(CMinusMinusParser.IdContext ctx);
}