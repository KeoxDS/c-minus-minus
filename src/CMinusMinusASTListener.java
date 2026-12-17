import ast.*;
import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTree;
import org.antlr.v4.runtime.tree.ParseTreeProperty;

import java.util.ArrayList;
import java.util.List;

/**
 * Builds the Abstract Syntax Tree (AST) bottom-up using ANTLR's {@code exit*}
 * listener methods and {@link ParseTreeProperty} to pass child AST nodes up to parents.
 */
public class CMinusMinusASTListener extends CMinusMinusParserBaseListener {
    private final ParseTreeProperty<ASTNode> astNodes = new ParseTreeProperty<>();
    private final ParseTreeProperty<DataType> dataTypes = new ParseTreeProperty<>();
    private final ParseTreeProperty<List<VarDeclNode>> varDeclLists = new ParseTreeProperty<>();
    private final ParseTreeProperty<List<StatementNode>> stmtLists = new ParseTreeProperty<>();
    private final ParseTreeProperty<List<ExpressionNode>> exprLists = new ParseTreeProperty<>();

    private ProgramNode programNode;

    public ProgramNode getProgramNode() {
        return programNode;
    }

    private int lineOf(ParserRuleContext ctx) {
        return ctx.getStart() != null ? ctx.getStart().getLine() : 0;
    }

    @Override
    public void exitProgram(CMinusMinusParser.ProgramContext ctx) {
        List<DeclarationNode> declarations = new ArrayList<>();
        if (ctx.children != null) {
            for (ParseTree child : ctx.children) {
                ASTNode node = astNodes.get(child);
                if (node instanceof DeclarationNode decl) {
                    declarations.add(decl);
                }
            }
        }
        programNode = new ProgramNode(declarations, lineOf(ctx));
        astNodes.put(ctx, programNode);
    }

    @Override
    public void exitType(CMinusMinusParser.TypeContext ctx) {
        DataType type;
        if (ctx.INT() != null) {
            type = DataType.INT;
        } else if (ctx.BOOL() != null) {
            type = DataType.BOOL;
        } else {
            type = DataType.VOID;
        }
        dataTypes.put(ctx, type);
    }

    @Override
    public void exitVarDecl(CMinusMinusParser.VarDeclContext ctx) {
        DataType type = dataTypes.get(ctx.type());
        String name = ctx.id().getText();
        Integer arraySize = ctx.INTLITERAL() != null
                ? Integer.parseInt(ctx.INTLITERAL().getText())
                : null;
        astNodes.put(ctx, new VarDeclNode(type, name, arraySize, lineOf(ctx)));
    }

    @Override
    public void exitFormalDecl(CMinusMinusParser.FormalDeclContext ctx) {
        DataType type = dataTypes.get(ctx.type());
        String name = ctx.id().getText();
        astNodes.put(ctx, new VarDeclNode(type, name, null, lineOf(ctx)));
    }

    @Override
    public void exitFormalsList(CMinusMinusParser.FormalsListContext ctx) {
        List<VarDeclNode> params = new ArrayList<>();
        for (CMinusMinusParser.FormalDeclContext formalCtx : ctx.formalDecl()) {
            params.add((VarDeclNode) astNodes.get(formalCtx));
        }
        varDeclLists.put(ctx, params);
    }

    @Override
    public void exitParameters(CMinusMinusParser.ParametersContext ctx) {
        List<VarDeclNode> params = ctx.formalsList() != null
                ? varDeclLists.get(ctx.formalsList())
                : List.of();
        varDeclLists.put(ctx, params);
    }

    @Override
    public void exitDeclList(CMinusMinusParser.DeclListContext ctx) {
        List<VarDeclNode> decls = new ArrayList<>();
        for (CMinusMinusParser.VarDeclContext varCtx : ctx.varDecl()) {
            decls.add((VarDeclNode) astNodes.get(varCtx));
        }
        varDeclLists.put(ctx, decls);
    }

    @Override
    public void exitStmtList(CMinusMinusParser.StmtListContext ctx) {
        List<StatementNode> stmts = new ArrayList<>();
        for (CMinusMinusParser.StmtContext stmtCtx : ctx.stmt()) {
            stmts.add((StatementNode) astNodes.get(stmtCtx));
        }
        stmtLists.put(ctx, stmts);
    }

    @Override
    public void exitBlock(CMinusMinusParser.BlockContext ctx) {
        List<VarDeclNode> decls = varDeclLists.get(ctx.declList());
        List<StatementNode> stmts = stmtLists.get(ctx.stmtList());
        astNodes.put(ctx, new BlockNode(decls, stmts, lineOf(ctx)));
    }

    @Override
    public void exitFnDecl(CMinusMinusParser.FnDeclContext ctx) {
        DataType returnType = dataTypes.get(ctx.type());
        String name = ctx.id().getText();
        List<VarDeclNode> params = varDeclLists.get(ctx.parameters());
        BlockNode body = (BlockNode) astNodes.get(ctx.block());
        astNodes.put(ctx, new FnDeclNode(returnType, name, params, body, lineOf(ctx)));
    }

    @Override
    public void exitStmt(CMinusMinusParser.StmtContext ctx) {
        int line = lineOf(ctx);
        StatementNode stmtNode;
        if (ctx.CIN() != null) {
            String name = ctx.id().getText();
            int idLine = lineOf(ctx.id());
            ExpressionNode target = ctx.exp() != null
                    ? new ArrayAccessNode(name, (ExpressionNode) astNodes.get(ctx.exp()), idLine)
                    : new VarRefNode(name, idLine);
            stmtNode = new ReadNode(target, line);
        } else if (ctx.COUT() != null) {
            stmtNode = new WriteNode((ExpressionNode) astNodes.get(ctx.exp()), line);
        } else if (ctx.ASSIGN() != null) {
            ExpressionNode target = ctx.subscriptExpr() != null
                    ? (ExpressionNode) astNodes.get(ctx.subscriptExpr())
                    : new VarRefNode(ctx.id().getText(), lineOf(ctx.id()));
            stmtNode = new AssignNode(target, (ExpressionNode) astNodes.get(ctx.exp()), line);
        } else if (ctx.IF() != null) {
            ExpressionNode condition = (ExpressionNode) astNodes.get(ctx.exp());
            BlockNode thenBlock = (BlockNode) astNodes.get(ctx.block(0));
            BlockNode elseBlock = ctx.block().size() > 1
                    ? (BlockNode) astNodes.get(ctx.block(1))
                    : null;
            stmtNode = new IfNode(condition, thenBlock, elseBlock, line);
        } else if (ctx.WHILE() != null) {
            ExpressionNode condition = (ExpressionNode) astNodes.get(ctx.exp());
            BlockNode body = (BlockNode) astNodes.get(ctx.block(0));
            stmtNode = new WhileNode(condition, body, line);
        } else if (ctx.RETURN() != null) {
            ExpressionNode value = ctx.exp() != null
                    ? (ExpressionNode) astNodes.get(ctx.exp())
                    : null;
            stmtNode = new ReturnNode(value, line);
        } else {
            stmtNode = (StatementNode) astNodes.get(ctx.fnCallStmt());
        }
        astNodes.put(ctx, stmtNode);
    }

    @Override
    public void exitExp(CMinusMinusParser.ExpContext ctx) {
        int line = lineOf(ctx);
        ASTNode node;
        if (ctx.exp().size() == 2) {
            ExpressionNode left = (ExpressionNode) astNodes.get(ctx.exp(0));
            ExpressionNode right = (ExpressionNode) astNodes.get(ctx.exp(1));
            node = new BinaryOpNode(left, resolveBinaryOperator(ctx), right, line);
        } else if (ctx.NOT() != null) {
            ExpressionNode operand = (ExpressionNode) astNodes.get(ctx.exp(0));
            node = new UnaryOpNode(UnaryOpNode.Operator.NOT, operand, line);
        } else if (ctx.MINUS() != null) {
            ExpressionNode operand = (ExpressionNode) astNodes.get(ctx.atom());
            node = new UnaryOpNode(UnaryOpNode.Operator.NEGATE, operand, line);
        } else {
            node = astNodes.get(ctx.atom());
        }
        astNodes.put(ctx, node);
    }

    @Override
    public void exitAtom(CMinusMinusParser.AtomContext ctx) {
        int line = lineOf(ctx);
        ASTNode node;
        if (ctx.INTLITERAL() != null) {
            node = new IntLiteralNode(Integer.parseInt(ctx.INTLITERAL().getText()), line);
        } else if (ctx.STRINGLITERAL() != null) {
            node = new StringLiteralNode(ctx.STRINGLITERAL().getText(), line);
        } else if (ctx.TRUE() != null) {
            node = new BoolLiteralNode(true, line);
        } else if (ctx.FALSE() != null) {
            node = new BoolLiteralNode(false, line);
        } else if (ctx.exp() != null) {
            node = astNodes.get(ctx.exp());
        } else if (ctx.fnCallExpr() != null) {
            node = astNodes.get(ctx.fnCallExpr());
        } else if (ctx.subscriptExpr() != null) {
            node = astNodes.get(ctx.subscriptExpr());
        } else {
            node = new VarRefNode(ctx.id().getText(), line);
        }
        astNodes.put(ctx, node);
    }

    @Override
    public void exitFnCallExpr(CMinusMinusParser.FnCallExprContext ctx) {
        astNodes.put(ctx, buildFnCall(ctx.id(), ctx.actualList(), lineOf(ctx)));
    }

    @Override
    public void exitFnCallStmt(CMinusMinusParser.FnCallStmtContext ctx) {
        astNodes.put(ctx, buildFnCall(ctx.id(), ctx.actualList(), lineOf(ctx)));
    }

    @Override
    public void exitActualList(CMinusMinusParser.ActualListContext ctx) {
        List<ExpressionNode> args = new ArrayList<>();
        for (CMinusMinusParser.ExpContext expCtx : ctx.exp()) {
            args.add((ExpressionNode) astNodes.get(expCtx));
        }
        exprLists.put(ctx, args);
    }

    @Override
    public void exitSubscriptExpr(CMinusMinusParser.SubscriptExprContext ctx) {
        String name = ctx.id().getText();
        ExpressionNode index = (ExpressionNode) astNodes.get(ctx.exp());
        astNodes.put(ctx, new ArrayAccessNode(name, index, lineOf(ctx)));
    }

    private FnCallNode buildFnCall(
            CMinusMinusParser.IdContext idCtx,
            CMinusMinusParser.ActualListContext actualListCtx,
            int line
    ) {
        List<ExpressionNode> args = actualListCtx != null
                ? exprLists.get(actualListCtx)
                : List.of();
        return new FnCallNode(idCtx.getText(), args, line);
    }

    private BinaryOpNode.Operator resolveBinaryOperator(CMinusMinusParser.ExpContext ctx) {
        if (ctx.STAR() != null) return BinaryOpNode.Operator.MULTIPLY;
        if (ctx.SLASH() != null) return BinaryOpNode.Operator.DIVIDE;
        if (ctx.PLUS() != null) return BinaryOpNode.Operator.ADD;
        if (ctx.MINUS() != null) return BinaryOpNode.Operator.SUBTRACT;
        if (ctx.LESS() != null) return BinaryOpNode.Operator.LESS;
        if (ctx.GREATER() != null) return BinaryOpNode.Operator.GREATER;
        if (ctx.LESSEQ() != null) return BinaryOpNode.Operator.LESS_EQUAL;
        if (ctx.GREATEREQ() != null) return BinaryOpNode.Operator.GREATER_EQUAL;
        if (ctx.EQEQ() != null) return BinaryOpNode.Operator.EQUAL;
        if (ctx.NOTEQ() != null) return BinaryOpNode.Operator.NOT_EQUAL;
        if (ctx.ANDAND() != null) return BinaryOpNode.Operator.AND;
        if (ctx.OROR() != null) return BinaryOpNode.Operator.OR;
        throw new IllegalStateException("Unknown binary operator in expression: " + ctx.getText());
    }
}
