parser grammar CMinusMinusParser;

options {
    tokenVocab = CMinusMinusLexer;
}

// Program & Declarations

program
    : (varDecl | fnDecl)* EOF
    ;

varDecl
    : type id SEMICOLON
    | type id LBRACKET INTLITERAL RBRACKET SEMICOLON
    ;

type
    : INT
    | BOOL
    | VOID
    ;

fnDecl
    : type id parameters block
    ;

parameters
    : LPAREN RPAREN
    | LPAREN formalsList RPAREN
    ;

formalsList
    : formalDecl (COMMA formalDecl)*
    ;

formalDecl
    : type id
    ;

block
    : LBRACE declList stmtList RBRACE
    ;

declList
    : varDecl*
    ;

stmtList
    : stmt*
    ;

// Statements

stmt
    : CIN READ id SEMICOLON
    | CIN READ id LBRACKET exp RBRACKET SEMICOLON
    | COUT WRITE exp SEMICOLON
    | subscriptExpr ASSIGN exp SEMICOLON
    | id ASSIGN exp SEMICOLON
    | IF LPAREN exp RPAREN block ELSE block
    | IF LPAREN exp RPAREN block
    | WHILE LPAREN exp RPAREN block
    | RETURN exp SEMICOLON
    | RETURN SEMICOLON
    | fnCallStmt SEMICOLON
    ;

// Expressions & Operator Precedence
// Precedence order specified in C--:
//   1. Unary ! and unary - (highest)
//   2. *, /
//   3. +, -
//   4. Comparisons: <, >, <=, >=, ==, !=
//   5. &&
//   6. || (lowest)

exp
    : NOT exp
    | MINUS atom
    | exp (STAR | SLASH) exp
    | exp (PLUS | MINUS) exp
    | exp (LESS | GREATER | LESSEQ | GREATEREQ | EQEQ | NOTEQ) exp
    | exp ANDAND exp
    | exp OROR exp
    | atom
    ;

// blocks of expressions that don't need operator evaluation:
atom
    : INTLITERAL
    | STRINGLITERAL
    | TRUE
    | FALSE
    | LPAREN exp RPAREN // parantheses expressions ( exp )
    | fnCallExpr // function calls foo(1,2)
    | subscriptExpr // array accesses arr[i]
    | id
    ;

fnCallExpr
    : id LPAREN RPAREN
    | id LPAREN actualList RPAREN
    ;

fnCallStmt
    : id LPAREN RPAREN
    | id LPAREN actualList RPAREN
    ;

actualList
    : exp (COMMA exp)*
    ;

subscriptExpr
    : id LBRACKET exp RBRACKET
    ;

id
    : ID
    ;
