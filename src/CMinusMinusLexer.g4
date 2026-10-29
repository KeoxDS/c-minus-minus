lexer grammar CMinusMinusLexer;

// ==========================================
// 1. Reserved Words
// ==========================================
INT      : 'int' ;
BOOL     : 'bool' ;
VOID     : 'void' ;
TRUE     : 'true' ;
FALSE    : 'false' ;
IF       : 'if' ;
ELSE     : 'else' ;
WHILE    : 'while' ;
RETURN   : 'return' ;
CIN      : 'cin' ;
COUT     : 'cout' ;

// ==========================================
// 2. Operators and Punctuation
// ==========================================
// Two-character operators must precede single-character operators
ASSIGN        : '=' ;
LESS          : '<' ;
GREATER       : '>' ;
LESSEQ        : '<=' ;
GREATEREQ     : '>=' ;
EQEQ          : '==' ;
NOTEQ         : '!=' ;
NOT           : '!' ;
ANDAND        : '&&' ;
OROR          : '||' ;
READ          : '>>' ;
WRITE         : '<<' ;

PLUS          : '+' ;
MINUS         : '-' ;
STAR          : '*' ;
SLASH         : '/' ;

LBRACE        : '{' ;
RBRACE        : '}' ;
LPAREN        : '(' ;
RPAREN        : ')' ;
LBRACKET      : '[' ;
RBRACKET      : ']' ;
SEMICOLON     : ';' ;
COMMA         : ',' ;

// ==========================================
// 3. Literals & Identifiers
// ==========================================
// Integer literals: one or more digits
INTLITERAL    : [0-9]+ ;

// Identifiers: letters or underscores followed by letters, digits, or underscores
ID            : [a-zA-Z_] [a-zA-Z0-9_]* ;

// String literals: enclosed in quotes; allows escaped quotes, backslash, t, n, etc.
STRINGLITERAL : '"' ( ~["\\\r\n] | '\\' ['"\\tn] )* '"' ;

// ==========================================
// 4. Comments & Whitespace (Skipped)
// ==========================================
// Single-line comments starting with // or #
COMMENT       : ('//' | '#') ~[\r\n]* -> skip ;

// Whitespace (spaces, tabs, newlines)
WS            : [ \t\r\n]+ -> skip ;

// ==========================================
// 5. Error Catch-All (Invalid Characters)
// ==========================================
// Captures any character not matched by earlier rules
ERROR_CHAR    : . ;