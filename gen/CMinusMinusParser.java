// Generated from C:/Users/keoxd/Desktop/school/an 4/TD/CMinusMinus/src/CMinusMinusParser.g4 by ANTLR 4.13.2
import org.antlr.v4.runtime.atn.*;
import org.antlr.v4.runtime.dfa.DFA;
import org.antlr.v4.runtime.*;
import org.antlr.v4.runtime.misc.*;
import org.antlr.v4.runtime.tree.*;
import java.util.List;
import java.util.Iterator;
import java.util.ArrayList;

@SuppressWarnings({"all", "warnings", "unchecked", "unused", "cast", "CheckReturnValue", "this-escape"})
public class CMinusMinusParser extends Parser {
	static { RuntimeMetaData.checkVersion("4.13.2", RuntimeMetaData.VERSION); }

	protected static final DFA[] _decisionToDFA;
	protected static final PredictionContextCache _sharedContextCache =
		new PredictionContextCache();
	public static final int
		INT=1, BOOL=2, VOID=3, TRUE=4, FALSE=5, IF=6, ELSE=7, WHILE=8, RETURN=9, 
		CIN=10, COUT=11, ASSIGN=12, LESS=13, GREATER=14, LESSEQ=15, GREATEREQ=16, 
		EQEQ=17, NOTEQ=18, NOT=19, ANDAND=20, OROR=21, READ=22, WRITE=23, PLUS=24, 
		MINUS=25, STAR=26, SLASH=27, LBRACE=28, RBRACE=29, LPAREN=30, RPAREN=31, 
		LBRACKET=32, RBRACKET=33, SEMICOLON=34, COMMA=35, INTLITERAL=36, ID=37, 
		STRINGLITERAL=38, COMMENT=39, WS=40, ERROR_CHAR=41;
	public static final int
		RULE_program = 0, RULE_varDecl = 1, RULE_type = 2, RULE_fnDecl = 3, RULE_parameters = 4, 
		RULE_formalsList = 5, RULE_formalDecl = 6, RULE_block = 7, RULE_declList = 8, 
		RULE_stmtList = 9, RULE_stmt = 10, RULE_exp = 11, RULE_atom = 12, RULE_fnCallExpr = 13, 
		RULE_fnCallStmt = 14, RULE_actualList = 15, RULE_subscriptExpr = 16, RULE_id = 17;
	private static String[] makeRuleNames() {
		return new String[] {
			"program", "varDecl", "type", "fnDecl", "parameters", "formalsList", 
			"formalDecl", "block", "declList", "stmtList", "stmt", "exp", "atom", 
			"fnCallExpr", "fnCallStmt", "actualList", "subscriptExpr", "id"
		};
	}
	public static final String[] ruleNames = makeRuleNames();

	private static String[] makeLiteralNames() {
		return new String[] {
			null, "'int'", "'bool'", "'void'", "'true'", "'false'", "'if'", "'else'", 
			"'while'", "'return'", "'cin'", "'cout'", "'='", "'<'", "'>'", "'<='", 
			"'>='", "'=='", "'!='", "'!'", "'&&'", "'||'", "'>>'", "'<<'", "'+'", 
			"'-'", "'*'", "'/'", "'{'", "'}'", "'('", "')'", "'['", "']'", "';'", 
			"','"
		};
	}
	private static final String[] _LITERAL_NAMES = makeLiteralNames();
	private static String[] makeSymbolicNames() {
		return new String[] {
			null, "INT", "BOOL", "VOID", "TRUE", "FALSE", "IF", "ELSE", "WHILE", 
			"RETURN", "CIN", "COUT", "ASSIGN", "LESS", "GREATER", "LESSEQ", "GREATEREQ", 
			"EQEQ", "NOTEQ", "NOT", "ANDAND", "OROR", "READ", "WRITE", "PLUS", "MINUS", 
			"STAR", "SLASH", "LBRACE", "RBRACE", "LPAREN", "RPAREN", "LBRACKET", 
			"RBRACKET", "SEMICOLON", "COMMA", "INTLITERAL", "ID", "STRINGLITERAL", 
			"COMMENT", "WS", "ERROR_CHAR"
		};
	}
	private static final String[] _SYMBOLIC_NAMES = makeSymbolicNames();
	public static final Vocabulary VOCABULARY = new VocabularyImpl(_LITERAL_NAMES, _SYMBOLIC_NAMES);

	/**
	 * @deprecated Use {@link #VOCABULARY} instead.
	 */
	@Deprecated
	public static final String[] tokenNames;
	static {
		tokenNames = new String[_SYMBOLIC_NAMES.length];
		for (int i = 0; i < tokenNames.length; i++) {
			tokenNames[i] = VOCABULARY.getLiteralName(i);
			if (tokenNames[i] == null) {
				tokenNames[i] = VOCABULARY.getSymbolicName(i);
			}

			if (tokenNames[i] == null) {
				tokenNames[i] = "<INVALID>";
			}
		}
	}

	@Override
	@Deprecated
	public String[] getTokenNames() {
		return tokenNames;
	}

	@Override

	public Vocabulary getVocabulary() {
		return VOCABULARY;
	}

	@Override
	public String getGrammarFileName() { return "CMinusMinusParser.g4"; }

	@Override
	public String[] getRuleNames() { return ruleNames; }

	@Override
	public String getSerializedATN() { return _serializedATN; }

	@Override
	public ATN getATN() { return _ATN; }

	public CMinusMinusParser(TokenStream input) {
		super(input);
		_interp = new ParserATNSimulator(this,_ATN,_decisionToDFA,_sharedContextCache);
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ProgramContext extends ParserRuleContext {
		public TerminalNode EOF() { return getToken(CMinusMinusParser.EOF, 0); }
		public List<VarDeclContext> varDecl() {
			return getRuleContexts(VarDeclContext.class);
		}
		public VarDeclContext varDecl(int i) {
			return getRuleContext(VarDeclContext.class,i);
		}
		public List<FnDeclContext> fnDecl() {
			return getRuleContexts(FnDeclContext.class);
		}
		public FnDeclContext fnDecl(int i) {
			return getRuleContext(FnDeclContext.class,i);
		}
		public ProgramContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_program; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterProgram(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitProgram(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitProgram(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ProgramContext program() throws RecognitionException {
		ProgramContext _localctx = new ProgramContext(_ctx, getState());
		enterRule(_localctx, 0, RULE_program);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(40);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 14L) != 0)) {
				{
				setState(38);
				_errHandler.sync(this);
				switch ( getInterpreter().adaptivePredict(_input,0,_ctx) ) {
				case 1:
					{
					setState(36);
					varDecl();
					}
					break;
				case 2:
					{
					setState(37);
					fnDecl();
					}
					break;
				}
				}
				setState(42);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			setState(43);
			match(EOF);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class VarDeclContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(CMinusMinusParser.SEMICOLON, 0); }
		public TerminalNode LBRACKET() { return getToken(CMinusMinusParser.LBRACKET, 0); }
		public TerminalNode INTLITERAL() { return getToken(CMinusMinusParser.INTLITERAL, 0); }
		public TerminalNode RBRACKET() { return getToken(CMinusMinusParser.RBRACKET, 0); }
		public VarDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_varDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterVarDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitVarDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitVarDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final VarDeclContext varDecl() throws RecognitionException {
		VarDeclContext _localctx = new VarDeclContext(_ctx, getState());
		enterRule(_localctx, 2, RULE_varDecl);
		try {
			setState(56);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,2,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(45);
				type();
				setState(46);
				id();
				setState(47);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(49);
				type();
				setState(50);
				id();
				setState(51);
				match(LBRACKET);
				setState(52);
				match(INTLITERAL);
				setState(53);
				match(RBRACKET);
				setState(54);
				match(SEMICOLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class TypeContext extends ParserRuleContext {
		public TerminalNode INT() { return getToken(CMinusMinusParser.INT, 0); }
		public TerminalNode BOOL() { return getToken(CMinusMinusParser.BOOL, 0); }
		public TerminalNode VOID() { return getToken(CMinusMinusParser.VOID, 0); }
		public TypeContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_type; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterType(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitType(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitType(this);
			else return visitor.visitChildren(this);
		}
	}

	public final TypeContext type() throws RecognitionException {
		TypeContext _localctx = new TypeContext(_ctx, getState());
		enterRule(_localctx, 4, RULE_type);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(58);
			_la = _input.LA(1);
			if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 14L) != 0)) ) {
			_errHandler.recoverInline(this);
			}
			else {
				if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
				_errHandler.reportMatch(this);
				consume();
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FnDeclContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public ParametersContext parameters() {
			return getRuleContext(ParametersContext.class,0);
		}
		public BlockContext block() {
			return getRuleContext(BlockContext.class,0);
		}
		public FnDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fnDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterFnDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitFnDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitFnDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FnDeclContext fnDecl() throws RecognitionException {
		FnDeclContext _localctx = new FnDeclContext(_ctx, getState());
		enterRule(_localctx, 6, RULE_fnDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(60);
			type();
			setState(61);
			id();
			setState(62);
			parameters();
			setState(63);
			block();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ParametersContext extends ParserRuleContext {
		public TerminalNode LPAREN() { return getToken(CMinusMinusParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(CMinusMinusParser.RPAREN, 0); }
		public FormalsListContext formalsList() {
			return getRuleContext(FormalsListContext.class,0);
		}
		public ParametersContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_parameters; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterParameters(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitParameters(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitParameters(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ParametersContext parameters() throws RecognitionException {
		ParametersContext _localctx = new ParametersContext(_ctx, getState());
		enterRule(_localctx, 8, RULE_parameters);
		try {
			setState(71);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,3,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(65);
				match(LPAREN);
				setState(66);
				match(RPAREN);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(67);
				match(LPAREN);
				setState(68);
				formalsList();
				setState(69);
				match(RPAREN);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FormalsListContext extends ParserRuleContext {
		public List<FormalDeclContext> formalDecl() {
			return getRuleContexts(FormalDeclContext.class);
		}
		public FormalDeclContext formalDecl(int i) {
			return getRuleContext(FormalDeclContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(CMinusMinusParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(CMinusMinusParser.COMMA, i);
		}
		public FormalsListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_formalsList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterFormalsList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitFormalsList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitFormalsList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FormalsListContext formalsList() throws RecognitionException {
		FormalsListContext _localctx = new FormalsListContext(_ctx, getState());
		enterRule(_localctx, 10, RULE_formalsList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(73);
			formalDecl();
			setState(78);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(74);
				match(COMMA);
				setState(75);
				formalDecl();
				}
				}
				setState(80);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FormalDeclContext extends ParserRuleContext {
		public TypeContext type() {
			return getRuleContext(TypeContext.class,0);
		}
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public FormalDeclContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_formalDecl; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterFormalDecl(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitFormalDecl(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitFormalDecl(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FormalDeclContext formalDecl() throws RecognitionException {
		FormalDeclContext _localctx = new FormalDeclContext(_ctx, getState());
		enterRule(_localctx, 12, RULE_formalDecl);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(81);
			type();
			setState(82);
			id();
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class BlockContext extends ParserRuleContext {
		public TerminalNode LBRACE() { return getToken(CMinusMinusParser.LBRACE, 0); }
		public DeclListContext declList() {
			return getRuleContext(DeclListContext.class,0);
		}
		public StmtListContext stmtList() {
			return getRuleContext(StmtListContext.class,0);
		}
		public TerminalNode RBRACE() { return getToken(CMinusMinusParser.RBRACE, 0); }
		public BlockContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_block; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterBlock(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitBlock(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitBlock(this);
			else return visitor.visitChildren(this);
		}
	}

	public final BlockContext block() throws RecognitionException {
		BlockContext _localctx = new BlockContext(_ctx, getState());
		enterRule(_localctx, 14, RULE_block);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(84);
			match(LBRACE);
			setState(85);
			declList();
			setState(86);
			stmtList();
			setState(87);
			match(RBRACE);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class DeclListContext extends ParserRuleContext {
		public List<VarDeclContext> varDecl() {
			return getRuleContexts(VarDeclContext.class);
		}
		public VarDeclContext varDecl(int i) {
			return getRuleContext(VarDeclContext.class,i);
		}
		public DeclListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_declList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterDeclList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitDeclList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitDeclList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final DeclListContext declList() throws RecognitionException {
		DeclListContext _localctx = new DeclListContext(_ctx, getState());
		enterRule(_localctx, 16, RULE_declList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(92);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 14L) != 0)) {
				{
				{
				setState(89);
				varDecl();
				}
				}
				setState(94);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StmtListContext extends ParserRuleContext {
		public List<StmtContext> stmt() {
			return getRuleContexts(StmtContext.class);
		}
		public StmtContext stmt(int i) {
			return getRuleContext(StmtContext.class,i);
		}
		public StmtListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stmtList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterStmtList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitStmtList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitStmtList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StmtListContext stmtList() throws RecognitionException {
		StmtListContext _localctx = new StmtListContext(_ctx, getState());
		enterRule(_localctx, 18, RULE_stmtList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(98);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while ((((_la) & ~0x3f) == 0 && ((1L << _la) & 137438957376L) != 0)) {
				{
				{
				setState(95);
				stmt();
				}
				}
				setState(100);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class StmtContext extends ParserRuleContext {
		public TerminalNode CIN() { return getToken(CMinusMinusParser.CIN, 0); }
		public TerminalNode READ() { return getToken(CMinusMinusParser.READ, 0); }
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public TerminalNode SEMICOLON() { return getToken(CMinusMinusParser.SEMICOLON, 0); }
		public TerminalNode LBRACKET() { return getToken(CMinusMinusParser.LBRACKET, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public TerminalNode RBRACKET() { return getToken(CMinusMinusParser.RBRACKET, 0); }
		public TerminalNode COUT() { return getToken(CMinusMinusParser.COUT, 0); }
		public TerminalNode WRITE() { return getToken(CMinusMinusParser.WRITE, 0); }
		public SubscriptExprContext subscriptExpr() {
			return getRuleContext(SubscriptExprContext.class,0);
		}
		public TerminalNode ASSIGN() { return getToken(CMinusMinusParser.ASSIGN, 0); }
		public TerminalNode IF() { return getToken(CMinusMinusParser.IF, 0); }
		public TerminalNode LPAREN() { return getToken(CMinusMinusParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(CMinusMinusParser.RPAREN, 0); }
		public List<BlockContext> block() {
			return getRuleContexts(BlockContext.class);
		}
		public BlockContext block(int i) {
			return getRuleContext(BlockContext.class,i);
		}
		public TerminalNode ELSE() { return getToken(CMinusMinusParser.ELSE, 0); }
		public TerminalNode WHILE() { return getToken(CMinusMinusParser.WHILE, 0); }
		public TerminalNode RETURN() { return getToken(CMinusMinusParser.RETURN, 0); }
		public FnCallStmtContext fnCallStmt() {
			return getRuleContext(FnCallStmtContext.class,0);
		}
		public StmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_stmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final StmtContext stmt() throws RecognitionException {
		StmtContext _localctx = new StmtContext(_ctx, getState());
		enterRule(_localctx, 20, RULE_stmt);
		try {
			setState(158);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,7,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(101);
				match(CIN);
				setState(102);
				match(READ);
				setState(103);
				id();
				setState(104);
				match(SEMICOLON);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(106);
				match(CIN);
				setState(107);
				match(READ);
				setState(108);
				id();
				setState(109);
				match(LBRACKET);
				setState(110);
				exp(0);
				setState(111);
				match(RBRACKET);
				setState(112);
				match(SEMICOLON);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(114);
				match(COUT);
				setState(115);
				match(WRITE);
				setState(116);
				exp(0);
				setState(117);
				match(SEMICOLON);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(119);
				subscriptExpr();
				setState(120);
				match(ASSIGN);
				setState(121);
				exp(0);
				setState(122);
				match(SEMICOLON);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(124);
				id();
				setState(125);
				match(ASSIGN);
				setState(126);
				exp(0);
				setState(127);
				match(SEMICOLON);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(129);
				match(IF);
				setState(130);
				match(LPAREN);
				setState(131);
				exp(0);
				setState(132);
				match(RPAREN);
				setState(133);
				block();
				setState(134);
				match(ELSE);
				setState(135);
				block();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(137);
				match(IF);
				setState(138);
				match(LPAREN);
				setState(139);
				exp(0);
				setState(140);
				match(RPAREN);
				setState(141);
				block();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(143);
				match(WHILE);
				setState(144);
				match(LPAREN);
				setState(145);
				exp(0);
				setState(146);
				match(RPAREN);
				setState(147);
				block();
				}
				break;
			case 9:
				enterOuterAlt(_localctx, 9);
				{
				setState(149);
				match(RETURN);
				setState(150);
				exp(0);
				setState(151);
				match(SEMICOLON);
				}
				break;
			case 10:
				enterOuterAlt(_localctx, 10);
				{
				setState(153);
				match(RETURN);
				setState(154);
				match(SEMICOLON);
				}
				break;
			case 11:
				enterOuterAlt(_localctx, 11);
				{
				setState(155);
				fnCallStmt();
				setState(156);
				match(SEMICOLON);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ExpContext extends ParserRuleContext {
		public TerminalNode NOT() { return getToken(CMinusMinusParser.NOT, 0); }
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public TerminalNode MINUS() { return getToken(CMinusMinusParser.MINUS, 0); }
		public AtomContext atom() {
			return getRuleContext(AtomContext.class,0);
		}
		public TerminalNode STAR() { return getToken(CMinusMinusParser.STAR, 0); }
		public TerminalNode SLASH() { return getToken(CMinusMinusParser.SLASH, 0); }
		public TerminalNode PLUS() { return getToken(CMinusMinusParser.PLUS, 0); }
		public TerminalNode LESS() { return getToken(CMinusMinusParser.LESS, 0); }
		public TerminalNode GREATER() { return getToken(CMinusMinusParser.GREATER, 0); }
		public TerminalNode LESSEQ() { return getToken(CMinusMinusParser.LESSEQ, 0); }
		public TerminalNode GREATEREQ() { return getToken(CMinusMinusParser.GREATEREQ, 0); }
		public TerminalNode EQEQ() { return getToken(CMinusMinusParser.EQEQ, 0); }
		public TerminalNode NOTEQ() { return getToken(CMinusMinusParser.NOTEQ, 0); }
		public TerminalNode ANDAND() { return getToken(CMinusMinusParser.ANDAND, 0); }
		public TerminalNode OROR() { return getToken(CMinusMinusParser.OROR, 0); }
		public ExpContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_exp; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterExp(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitExp(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitExp(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ExpContext exp() throws RecognitionException {
		return exp(0);
	}

	private ExpContext exp(int _p) throws RecognitionException {
		ParserRuleContext _parentctx = _ctx;
		int _parentState = getState();
		ExpContext _localctx = new ExpContext(_ctx, _parentState);
		ExpContext _prevctx = _localctx;
		int _startState = 22;
		enterRecursionRule(_localctx, 22, RULE_exp, _p);
		int _la;
		try {
			int _alt;
			enterOuterAlt(_localctx, 1);
			{
			setState(166);
			_errHandler.sync(this);
			switch (_input.LA(1)) {
			case NOT:
				{
				setState(161);
				match(NOT);
				setState(162);
				exp(8);
				}
				break;
			case MINUS:
				{
				setState(163);
				match(MINUS);
				setState(164);
				atom();
				}
				break;
			case TRUE:
			case FALSE:
			case LPAREN:
			case INTLITERAL:
			case ID:
			case STRINGLITERAL:
				{
				setState(165);
				atom();
				}
				break;
			default:
				throw new NoViableAltException(this);
			}
			_ctx.stop = _input.LT(-1);
			setState(185);
			_errHandler.sync(this);
			_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			while ( _alt!=2 && _alt!=org.antlr.v4.runtime.atn.ATN.INVALID_ALT_NUMBER ) {
				if ( _alt==1 ) {
					if ( _parseListeners!=null ) triggerExitRuleEvent();
					_prevctx = _localctx;
					{
					setState(183);
					_errHandler.sync(this);
					switch ( getInterpreter().adaptivePredict(_input,9,_ctx) ) {
					case 1:
						{
						_localctx = new ExpContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(168);
						if (!(precpred(_ctx, 6))) throw new FailedPredicateException(this, "precpred(_ctx, 6)");
						setState(169);
						_la = _input.LA(1);
						if ( !(_la==STAR || _la==SLASH) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(170);
						exp(7);
						}
						break;
					case 2:
						{
						_localctx = new ExpContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(171);
						if (!(precpred(_ctx, 5))) throw new FailedPredicateException(this, "precpred(_ctx, 5)");
						setState(172);
						_la = _input.LA(1);
						if ( !(_la==PLUS || _la==MINUS) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(173);
						exp(6);
						}
						break;
					case 3:
						{
						_localctx = new ExpContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(174);
						if (!(precpred(_ctx, 4))) throw new FailedPredicateException(this, "precpred(_ctx, 4)");
						setState(175);
						_la = _input.LA(1);
						if ( !((((_la) & ~0x3f) == 0 && ((1L << _la) & 516096L) != 0)) ) {
						_errHandler.recoverInline(this);
						}
						else {
							if ( _input.LA(1)==Token.EOF ) matchedEOF = true;
							_errHandler.reportMatch(this);
							consume();
						}
						setState(176);
						exp(5);
						}
						break;
					case 4:
						{
						_localctx = new ExpContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(177);
						if (!(precpred(_ctx, 3))) throw new FailedPredicateException(this, "precpred(_ctx, 3)");
						setState(178);
						match(ANDAND);
						setState(179);
						exp(4);
						}
						break;
					case 5:
						{
						_localctx = new ExpContext(_parentctx, _parentState);
						pushNewRecursionContext(_localctx, _startState, RULE_exp);
						setState(180);
						if (!(precpred(_ctx, 2))) throw new FailedPredicateException(this, "precpred(_ctx, 2)");
						setState(181);
						match(OROR);
						setState(182);
						exp(3);
						}
						break;
					}
					} 
				}
				setState(187);
				_errHandler.sync(this);
				_alt = getInterpreter().adaptivePredict(_input,10,_ctx);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			unrollRecursionContexts(_parentctx);
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class AtomContext extends ParserRuleContext {
		public TerminalNode INTLITERAL() { return getToken(CMinusMinusParser.INTLITERAL, 0); }
		public TerminalNode STRINGLITERAL() { return getToken(CMinusMinusParser.STRINGLITERAL, 0); }
		public TerminalNode TRUE() { return getToken(CMinusMinusParser.TRUE, 0); }
		public TerminalNode FALSE() { return getToken(CMinusMinusParser.FALSE, 0); }
		public TerminalNode LPAREN() { return getToken(CMinusMinusParser.LPAREN, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public TerminalNode RPAREN() { return getToken(CMinusMinusParser.RPAREN, 0); }
		public FnCallExprContext fnCallExpr() {
			return getRuleContext(FnCallExprContext.class,0);
		}
		public SubscriptExprContext subscriptExpr() {
			return getRuleContext(SubscriptExprContext.class,0);
		}
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public AtomContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_atom; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterAtom(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitAtom(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitAtom(this);
			else return visitor.visitChildren(this);
		}
	}

	public final AtomContext atom() throws RecognitionException {
		AtomContext _localctx = new AtomContext(_ctx, getState());
		enterRule(_localctx, 24, RULE_atom);
		try {
			setState(199);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,11,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(188);
				match(INTLITERAL);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(189);
				match(STRINGLITERAL);
				}
				break;
			case 3:
				enterOuterAlt(_localctx, 3);
				{
				setState(190);
				match(TRUE);
				}
				break;
			case 4:
				enterOuterAlt(_localctx, 4);
				{
				setState(191);
				match(FALSE);
				}
				break;
			case 5:
				enterOuterAlt(_localctx, 5);
				{
				setState(192);
				match(LPAREN);
				setState(193);
				exp(0);
				setState(194);
				match(RPAREN);
				}
				break;
			case 6:
				enterOuterAlt(_localctx, 6);
				{
				setState(196);
				fnCallExpr();
				}
				break;
			case 7:
				enterOuterAlt(_localctx, 7);
				{
				setState(197);
				subscriptExpr();
				}
				break;
			case 8:
				enterOuterAlt(_localctx, 8);
				{
				setState(198);
				id();
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FnCallExprContext extends ParserRuleContext {
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(CMinusMinusParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(CMinusMinusParser.RPAREN, 0); }
		public ActualListContext actualList() {
			return getRuleContext(ActualListContext.class,0);
		}
		public FnCallExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fnCallExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterFnCallExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitFnCallExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitFnCallExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FnCallExprContext fnCallExpr() throws RecognitionException {
		FnCallExprContext _localctx = new FnCallExprContext(_ctx, getState());
		enterRule(_localctx, 26, RULE_fnCallExpr);
		try {
			setState(210);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,12,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(201);
				id();
				setState(202);
				match(LPAREN);
				setState(203);
				match(RPAREN);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(205);
				id();
				setState(206);
				match(LPAREN);
				setState(207);
				actualList();
				setState(208);
				match(RPAREN);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class FnCallStmtContext extends ParserRuleContext {
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public TerminalNode LPAREN() { return getToken(CMinusMinusParser.LPAREN, 0); }
		public TerminalNode RPAREN() { return getToken(CMinusMinusParser.RPAREN, 0); }
		public ActualListContext actualList() {
			return getRuleContext(ActualListContext.class,0);
		}
		public FnCallStmtContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_fnCallStmt; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterFnCallStmt(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitFnCallStmt(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitFnCallStmt(this);
			else return visitor.visitChildren(this);
		}
	}

	public final FnCallStmtContext fnCallStmt() throws RecognitionException {
		FnCallStmtContext _localctx = new FnCallStmtContext(_ctx, getState());
		enterRule(_localctx, 28, RULE_fnCallStmt);
		try {
			setState(221);
			_errHandler.sync(this);
			switch ( getInterpreter().adaptivePredict(_input,13,_ctx) ) {
			case 1:
				enterOuterAlt(_localctx, 1);
				{
				setState(212);
				id();
				setState(213);
				match(LPAREN);
				setState(214);
				match(RPAREN);
				}
				break;
			case 2:
				enterOuterAlt(_localctx, 2);
				{
				setState(216);
				id();
				setState(217);
				match(LPAREN);
				setState(218);
				actualList();
				setState(219);
				match(RPAREN);
				}
				break;
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class ActualListContext extends ParserRuleContext {
		public List<ExpContext> exp() {
			return getRuleContexts(ExpContext.class);
		}
		public ExpContext exp(int i) {
			return getRuleContext(ExpContext.class,i);
		}
		public List<TerminalNode> COMMA() { return getTokens(CMinusMinusParser.COMMA); }
		public TerminalNode COMMA(int i) {
			return getToken(CMinusMinusParser.COMMA, i);
		}
		public ActualListContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_actualList; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterActualList(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitActualList(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitActualList(this);
			else return visitor.visitChildren(this);
		}
	}

	public final ActualListContext actualList() throws RecognitionException {
		ActualListContext _localctx = new ActualListContext(_ctx, getState());
		enterRule(_localctx, 30, RULE_actualList);
		int _la;
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(223);
			exp(0);
			setState(228);
			_errHandler.sync(this);
			_la = _input.LA(1);
			while (_la==COMMA) {
				{
				{
				setState(224);
				match(COMMA);
				setState(225);
				exp(0);
				}
				}
				setState(230);
				_errHandler.sync(this);
				_la = _input.LA(1);
			}
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class SubscriptExprContext extends ParserRuleContext {
		public IdContext id() {
			return getRuleContext(IdContext.class,0);
		}
		public TerminalNode LBRACKET() { return getToken(CMinusMinusParser.LBRACKET, 0); }
		public ExpContext exp() {
			return getRuleContext(ExpContext.class,0);
		}
		public TerminalNode RBRACKET() { return getToken(CMinusMinusParser.RBRACKET, 0); }
		public SubscriptExprContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_subscriptExpr; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterSubscriptExpr(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitSubscriptExpr(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitSubscriptExpr(this);
			else return visitor.visitChildren(this);
		}
	}

	public final SubscriptExprContext subscriptExpr() throws RecognitionException {
		SubscriptExprContext _localctx = new SubscriptExprContext(_ctx, getState());
		enterRule(_localctx, 32, RULE_subscriptExpr);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(231);
			id();
			setState(232);
			match(LBRACKET);
			setState(233);
			exp(0);
			setState(234);
			match(RBRACKET);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	@SuppressWarnings("CheckReturnValue")
	public static class IdContext extends ParserRuleContext {
		public TerminalNode ID() { return getToken(CMinusMinusParser.ID, 0); }
		public IdContext(ParserRuleContext parent, int invokingState) {
			super(parent, invokingState);
		}
		@Override public int getRuleIndex() { return RULE_id; }
		@Override
		public void enterRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).enterId(this);
		}
		@Override
		public void exitRule(ParseTreeListener listener) {
			if ( listener instanceof CMinusMinusParserListener ) ((CMinusMinusParserListener)listener).exitId(this);
		}
		@Override
		public <T> T accept(ParseTreeVisitor<? extends T> visitor) {
			if ( visitor instanceof CMinusMinusParserVisitor ) return ((CMinusMinusParserVisitor<? extends T>)visitor).visitId(this);
			else return visitor.visitChildren(this);
		}
	}

	public final IdContext id() throws RecognitionException {
		IdContext _localctx = new IdContext(_ctx, getState());
		enterRule(_localctx, 34, RULE_id);
		try {
			enterOuterAlt(_localctx, 1);
			{
			setState(236);
			match(ID);
			}
		}
		catch (RecognitionException re) {
			_localctx.exception = re;
			_errHandler.reportError(this, re);
			_errHandler.recover(this, re);
		}
		finally {
			exitRule();
		}
		return _localctx;
	}

	public boolean sempred(RuleContext _localctx, int ruleIndex, int predIndex) {
		switch (ruleIndex) {
		case 11:
			return exp_sempred((ExpContext)_localctx, predIndex);
		}
		return true;
	}
	private boolean exp_sempred(ExpContext _localctx, int predIndex) {
		switch (predIndex) {
		case 0:
			return precpred(_ctx, 6);
		case 1:
			return precpred(_ctx, 5);
		case 2:
			return precpred(_ctx, 4);
		case 3:
			return precpred(_ctx, 3);
		case 4:
			return precpred(_ctx, 2);
		}
		return true;
	}

	public static final String _serializedATN =
		"\u0004\u0001)\u00ef\u0002\u0000\u0007\u0000\u0002\u0001\u0007\u0001\u0002"+
		"\u0002\u0007\u0002\u0002\u0003\u0007\u0003\u0002\u0004\u0007\u0004\u0002"+
		"\u0005\u0007\u0005\u0002\u0006\u0007\u0006\u0002\u0007\u0007\u0007\u0002"+
		"\b\u0007\b\u0002\t\u0007\t\u0002\n\u0007\n\u0002\u000b\u0007\u000b\u0002"+
		"\f\u0007\f\u0002\r\u0007\r\u0002\u000e\u0007\u000e\u0002\u000f\u0007\u000f"+
		"\u0002\u0010\u0007\u0010\u0002\u0011\u0007\u0011\u0001\u0000\u0001\u0000"+
		"\u0005\u0000\'\b\u0000\n\u0000\f\u0000*\t\u0000\u0001\u0000\u0001\u0000"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001"+
		"\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0001\u0003\u0001"+
		"9\b\u0001\u0001\u0002\u0001\u0002\u0001\u0003\u0001\u0003\u0001\u0003"+
		"\u0001\u0003\u0001\u0003\u0001\u0004\u0001\u0004\u0001\u0004\u0001\u0004"+
		"\u0001\u0004\u0001\u0004\u0003\u0004H\b\u0004\u0001\u0005\u0001\u0005"+
		"\u0001\u0005\u0005\u0005M\b\u0005\n\u0005\f\u0005P\t\u0005\u0001\u0006"+
		"\u0001\u0006\u0001\u0006\u0001\u0007\u0001\u0007\u0001\u0007\u0001\u0007"+
		"\u0001\u0007\u0001\b\u0005\b[\b\b\n\b\f\b^\t\b\u0001\t\u0005\ta\b\t\n"+
		"\t\f\td\t\t\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001\n\u0001"+
		"\n\u0001\n\u0001\n\u0001\n\u0001\n\u0003\n\u009f\b\n\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0003\u000b\u00a7"+
		"\b\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0001"+
		"\u000b\u0001\u000b\u0001\u000b\u0001\u000b\u0005\u000b\u00b8\b\u000b\n"+
		"\u000b\f\u000b\u00bb\t\u000b\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001"+
		"\f\u0001\f\u0001\f\u0001\f\u0001\f\u0001\f\u0003\f\u00c8\b\f\u0001\r\u0001"+
		"\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0001\r\u0003\r\u00d3"+
		"\b\r\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0001"+
		"\u000e\u0001\u000e\u0001\u000e\u0001\u000e\u0003\u000e\u00de\b\u000e\u0001"+
		"\u000f\u0001\u000f\u0001\u000f\u0005\u000f\u00e3\b\u000f\n\u000f\f\u000f"+
		"\u00e6\t\u000f\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010\u0001\u0010"+
		"\u0001\u0011\u0001\u0011\u0001\u0011\u0000\u0001\u0016\u0012\u0000\u0002"+
		"\u0004\u0006\b\n\f\u000e\u0010\u0012\u0014\u0016\u0018\u001a\u001c\u001e"+
		" \"\u0000\u0004\u0001\u0000\u0001\u0003\u0001\u0000\u001a\u001b\u0001"+
		"\u0000\u0018\u0019\u0001\u0000\r\u0012\u00fe\u0000(\u0001\u0000\u0000"+
		"\u0000\u00028\u0001\u0000\u0000\u0000\u0004:\u0001\u0000\u0000\u0000\u0006"+
		"<\u0001\u0000\u0000\u0000\bG\u0001\u0000\u0000\u0000\nI\u0001\u0000\u0000"+
		"\u0000\fQ\u0001\u0000\u0000\u0000\u000eT\u0001\u0000\u0000\u0000\u0010"+
		"\\\u0001\u0000\u0000\u0000\u0012b\u0001\u0000\u0000\u0000\u0014\u009e"+
		"\u0001\u0000\u0000\u0000\u0016\u00a6\u0001\u0000\u0000\u0000\u0018\u00c7"+
		"\u0001\u0000\u0000\u0000\u001a\u00d2\u0001\u0000\u0000\u0000\u001c\u00dd"+
		"\u0001\u0000\u0000\u0000\u001e\u00df\u0001\u0000\u0000\u0000 \u00e7\u0001"+
		"\u0000\u0000\u0000\"\u00ec\u0001\u0000\u0000\u0000$\'\u0003\u0002\u0001"+
		"\u0000%\'\u0003\u0006\u0003\u0000&$\u0001\u0000\u0000\u0000&%\u0001\u0000"+
		"\u0000\u0000\'*\u0001\u0000\u0000\u0000(&\u0001\u0000\u0000\u0000()\u0001"+
		"\u0000\u0000\u0000)+\u0001\u0000\u0000\u0000*(\u0001\u0000\u0000\u0000"+
		"+,\u0005\u0000\u0000\u0001,\u0001\u0001\u0000\u0000\u0000-.\u0003\u0004"+
		"\u0002\u0000./\u0003\"\u0011\u0000/0\u0005\"\u0000\u000009\u0001\u0000"+
		"\u0000\u000012\u0003\u0004\u0002\u000023\u0003\"\u0011\u000034\u0005 "+
		"\u0000\u000045\u0005$\u0000\u000056\u0005!\u0000\u000067\u0005\"\u0000"+
		"\u000079\u0001\u0000\u0000\u00008-\u0001\u0000\u0000\u000081\u0001\u0000"+
		"\u0000\u00009\u0003\u0001\u0000\u0000\u0000:;\u0007\u0000\u0000\u0000"+
		";\u0005\u0001\u0000\u0000\u0000<=\u0003\u0004\u0002\u0000=>\u0003\"\u0011"+
		"\u0000>?\u0003\b\u0004\u0000?@\u0003\u000e\u0007\u0000@\u0007\u0001\u0000"+
		"\u0000\u0000AB\u0005\u001e\u0000\u0000BH\u0005\u001f\u0000\u0000CD\u0005"+
		"\u001e\u0000\u0000DE\u0003\n\u0005\u0000EF\u0005\u001f\u0000\u0000FH\u0001"+
		"\u0000\u0000\u0000GA\u0001\u0000\u0000\u0000GC\u0001\u0000\u0000\u0000"+
		"H\t\u0001\u0000\u0000\u0000IN\u0003\f\u0006\u0000JK\u0005#\u0000\u0000"+
		"KM\u0003\f\u0006\u0000LJ\u0001\u0000\u0000\u0000MP\u0001\u0000\u0000\u0000"+
		"NL\u0001\u0000\u0000\u0000NO\u0001\u0000\u0000\u0000O\u000b\u0001\u0000"+
		"\u0000\u0000PN\u0001\u0000\u0000\u0000QR\u0003\u0004\u0002\u0000RS\u0003"+
		"\"\u0011\u0000S\r\u0001\u0000\u0000\u0000TU\u0005\u001c\u0000\u0000UV"+
		"\u0003\u0010\b\u0000VW\u0003\u0012\t\u0000WX\u0005\u001d\u0000\u0000X"+
		"\u000f\u0001\u0000\u0000\u0000Y[\u0003\u0002\u0001\u0000ZY\u0001\u0000"+
		"\u0000\u0000[^\u0001\u0000\u0000\u0000\\Z\u0001\u0000\u0000\u0000\\]\u0001"+
		"\u0000\u0000\u0000]\u0011\u0001\u0000\u0000\u0000^\\\u0001\u0000\u0000"+
		"\u0000_a\u0003\u0014\n\u0000`_\u0001\u0000\u0000\u0000ad\u0001\u0000\u0000"+
		"\u0000b`\u0001\u0000\u0000\u0000bc\u0001\u0000\u0000\u0000c\u0013\u0001"+
		"\u0000\u0000\u0000db\u0001\u0000\u0000\u0000ef\u0005\n\u0000\u0000fg\u0005"+
		"\u0016\u0000\u0000gh\u0003\"\u0011\u0000hi\u0005\"\u0000\u0000i\u009f"+
		"\u0001\u0000\u0000\u0000jk\u0005\n\u0000\u0000kl\u0005\u0016\u0000\u0000"+
		"lm\u0003\"\u0011\u0000mn\u0005 \u0000\u0000no\u0003\u0016\u000b\u0000"+
		"op\u0005!\u0000\u0000pq\u0005\"\u0000\u0000q\u009f\u0001\u0000\u0000\u0000"+
		"rs\u0005\u000b\u0000\u0000st\u0005\u0017\u0000\u0000tu\u0003\u0016\u000b"+
		"\u0000uv\u0005\"\u0000\u0000v\u009f\u0001\u0000\u0000\u0000wx\u0003 \u0010"+
		"\u0000xy\u0005\f\u0000\u0000yz\u0003\u0016\u000b\u0000z{\u0005\"\u0000"+
		"\u0000{\u009f\u0001\u0000\u0000\u0000|}\u0003\"\u0011\u0000}~\u0005\f"+
		"\u0000\u0000~\u007f\u0003\u0016\u000b\u0000\u007f\u0080\u0005\"\u0000"+
		"\u0000\u0080\u009f\u0001\u0000\u0000\u0000\u0081\u0082\u0005\u0006\u0000"+
		"\u0000\u0082\u0083\u0005\u001e\u0000\u0000\u0083\u0084\u0003\u0016\u000b"+
		"\u0000\u0084\u0085\u0005\u001f\u0000\u0000\u0085\u0086\u0003\u000e\u0007"+
		"\u0000\u0086\u0087\u0005\u0007\u0000\u0000\u0087\u0088\u0003\u000e\u0007"+
		"\u0000\u0088\u009f\u0001\u0000\u0000\u0000\u0089\u008a\u0005\u0006\u0000"+
		"\u0000\u008a\u008b\u0005\u001e\u0000\u0000\u008b\u008c\u0003\u0016\u000b"+
		"\u0000\u008c\u008d\u0005\u001f\u0000\u0000\u008d\u008e\u0003\u000e\u0007"+
		"\u0000\u008e\u009f\u0001\u0000\u0000\u0000\u008f\u0090\u0005\b\u0000\u0000"+
		"\u0090\u0091\u0005\u001e\u0000\u0000\u0091\u0092\u0003\u0016\u000b\u0000"+
		"\u0092\u0093\u0005\u001f\u0000\u0000\u0093\u0094\u0003\u000e\u0007\u0000"+
		"\u0094\u009f\u0001\u0000\u0000\u0000\u0095\u0096\u0005\t\u0000\u0000\u0096"+
		"\u0097\u0003\u0016\u000b\u0000\u0097\u0098\u0005\"\u0000\u0000\u0098\u009f"+
		"\u0001\u0000\u0000\u0000\u0099\u009a\u0005\t\u0000\u0000\u009a\u009f\u0005"+
		"\"\u0000\u0000\u009b\u009c\u0003\u001c\u000e\u0000\u009c\u009d\u0005\""+
		"\u0000\u0000\u009d\u009f\u0001\u0000\u0000\u0000\u009ee\u0001\u0000\u0000"+
		"\u0000\u009ej\u0001\u0000\u0000\u0000\u009er\u0001\u0000\u0000\u0000\u009e"+
		"w\u0001\u0000\u0000\u0000\u009e|\u0001\u0000\u0000\u0000\u009e\u0081\u0001"+
		"\u0000\u0000\u0000\u009e\u0089\u0001\u0000\u0000\u0000\u009e\u008f\u0001"+
		"\u0000\u0000\u0000\u009e\u0095\u0001\u0000\u0000\u0000\u009e\u0099\u0001"+
		"\u0000\u0000\u0000\u009e\u009b\u0001\u0000\u0000\u0000\u009f\u0015\u0001"+
		"\u0000\u0000\u0000\u00a0\u00a1\u0006\u000b\uffff\uffff\u0000\u00a1\u00a2"+
		"\u0005\u0013\u0000\u0000\u00a2\u00a7\u0003\u0016\u000b\b\u00a3\u00a4\u0005"+
		"\u0019\u0000\u0000\u00a4\u00a7\u0003\u0018\f\u0000\u00a5\u00a7\u0003\u0018"+
		"\f\u0000\u00a6\u00a0\u0001\u0000\u0000\u0000\u00a6\u00a3\u0001\u0000\u0000"+
		"\u0000\u00a6\u00a5\u0001\u0000\u0000\u0000\u00a7\u00b9\u0001\u0000\u0000"+
		"\u0000\u00a8\u00a9\n\u0006\u0000\u0000\u00a9\u00aa\u0007\u0001\u0000\u0000"+
		"\u00aa\u00b8\u0003\u0016\u000b\u0007\u00ab\u00ac\n\u0005\u0000\u0000\u00ac"+
		"\u00ad\u0007\u0002\u0000\u0000\u00ad\u00b8\u0003\u0016\u000b\u0006\u00ae"+
		"\u00af\n\u0004\u0000\u0000\u00af\u00b0\u0007\u0003\u0000\u0000\u00b0\u00b8"+
		"\u0003\u0016\u000b\u0005\u00b1\u00b2\n\u0003\u0000\u0000\u00b2\u00b3\u0005"+
		"\u0014\u0000\u0000\u00b3\u00b8\u0003\u0016\u000b\u0004\u00b4\u00b5\n\u0002"+
		"\u0000\u0000\u00b5\u00b6\u0005\u0015\u0000\u0000\u00b6\u00b8\u0003\u0016"+
		"\u000b\u0003\u00b7\u00a8\u0001\u0000\u0000\u0000\u00b7\u00ab\u0001\u0000"+
		"\u0000\u0000\u00b7\u00ae\u0001\u0000\u0000\u0000\u00b7\u00b1\u0001\u0000"+
		"\u0000\u0000\u00b7\u00b4\u0001\u0000\u0000\u0000\u00b8\u00bb\u0001\u0000"+
		"\u0000\u0000\u00b9\u00b7\u0001\u0000\u0000\u0000\u00b9\u00ba\u0001\u0000"+
		"\u0000\u0000\u00ba\u0017\u0001\u0000\u0000\u0000\u00bb\u00b9\u0001\u0000"+
		"\u0000\u0000\u00bc\u00c8\u0005$\u0000\u0000\u00bd\u00c8\u0005&\u0000\u0000"+
		"\u00be\u00c8\u0005\u0004\u0000\u0000\u00bf\u00c8\u0005\u0005\u0000\u0000"+
		"\u00c0\u00c1\u0005\u001e\u0000\u0000\u00c1\u00c2\u0003\u0016\u000b\u0000"+
		"\u00c2\u00c3\u0005\u001f\u0000\u0000\u00c3\u00c8\u0001\u0000\u0000\u0000"+
		"\u00c4\u00c8\u0003\u001a\r\u0000\u00c5\u00c8\u0003 \u0010\u0000\u00c6"+
		"\u00c8\u0003\"\u0011\u0000\u00c7\u00bc\u0001\u0000\u0000\u0000\u00c7\u00bd"+
		"\u0001\u0000\u0000\u0000\u00c7\u00be\u0001\u0000\u0000\u0000\u00c7\u00bf"+
		"\u0001\u0000\u0000\u0000\u00c7\u00c0\u0001\u0000\u0000\u0000\u00c7\u00c4"+
		"\u0001\u0000\u0000\u0000\u00c7\u00c5\u0001\u0000\u0000\u0000\u00c7\u00c6"+
		"\u0001\u0000\u0000\u0000\u00c8\u0019\u0001\u0000\u0000\u0000\u00c9\u00ca"+
		"\u0003\"\u0011\u0000\u00ca\u00cb\u0005\u001e\u0000\u0000\u00cb\u00cc\u0005"+
		"\u001f\u0000\u0000\u00cc\u00d3\u0001\u0000\u0000\u0000\u00cd\u00ce\u0003"+
		"\"\u0011\u0000\u00ce\u00cf\u0005\u001e\u0000\u0000\u00cf\u00d0\u0003\u001e"+
		"\u000f\u0000\u00d0\u00d1\u0005\u001f\u0000\u0000\u00d1\u00d3\u0001\u0000"+
		"\u0000\u0000\u00d2\u00c9\u0001\u0000\u0000\u0000\u00d2\u00cd\u0001\u0000"+
		"\u0000\u0000\u00d3\u001b\u0001\u0000\u0000\u0000\u00d4\u00d5\u0003\"\u0011"+
		"\u0000\u00d5\u00d6\u0005\u001e\u0000\u0000\u00d6\u00d7\u0005\u001f\u0000"+
		"\u0000\u00d7\u00de\u0001\u0000\u0000\u0000\u00d8\u00d9\u0003\"\u0011\u0000"+
		"\u00d9\u00da\u0005\u001e\u0000\u0000\u00da\u00db\u0003\u001e\u000f\u0000"+
		"\u00db\u00dc\u0005\u001f\u0000\u0000\u00dc\u00de\u0001\u0000\u0000\u0000"+
		"\u00dd\u00d4\u0001\u0000\u0000\u0000\u00dd\u00d8\u0001\u0000\u0000\u0000"+
		"\u00de\u001d\u0001\u0000\u0000\u0000\u00df\u00e4\u0003\u0016\u000b\u0000"+
		"\u00e0\u00e1\u0005#\u0000\u0000\u00e1\u00e3\u0003\u0016\u000b\u0000\u00e2"+
		"\u00e0\u0001\u0000\u0000\u0000\u00e3\u00e6\u0001\u0000\u0000\u0000\u00e4"+
		"\u00e2\u0001\u0000\u0000\u0000\u00e4\u00e5\u0001\u0000\u0000\u0000\u00e5"+
		"\u001f\u0001\u0000\u0000\u0000\u00e6\u00e4\u0001\u0000\u0000\u0000\u00e7"+
		"\u00e8\u0003\"\u0011\u0000\u00e8\u00e9\u0005 \u0000\u0000\u00e9\u00ea"+
		"\u0003\u0016\u000b\u0000\u00ea\u00eb\u0005!\u0000\u0000\u00eb!\u0001\u0000"+
		"\u0000\u0000\u00ec\u00ed\u0005%\u0000\u0000\u00ed#\u0001\u0000\u0000\u0000"+
		"\u000f&(8GN\\b\u009e\u00a6\u00b7\u00b9\u00c7\u00d2\u00dd\u00e4";
	public static final ATN _ATN =
		new ATNDeserializer().deserialize(_serializedATN.toCharArray());
	static {
		_decisionToDFA = new DFA[_ATN.getNumberOfDecisions()];
		for (int i = 0; i < _ATN.getNumberOfDecisions(); i++) {
			_decisionToDFA[i] = new DFA(_ATN.getDecisionState(i), i);
		}
	}
}