package se.peopleandcode.purescriptpro.gen;

import com.intellij.lexer.FlexLexer;
import com.intellij.psi.tree.IElementType;

import static com.intellij.psi.TokenType.BAD_CHARACTER;
import static com.intellij.psi.TokenType.WHITE_SPACE;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;

%%

%{
  public _PurescriptLexer() {
    this((java.io.Reader)null);
  }
%}

%public
%class _PurescriptLexer
%implements FlexLexer
%function advance
%type IElementType
%unicode

EOL=\R
WHITE_SPACE=\s+

TOKEN_OPERATOR_LEFT_FAT_ARROW=<=
TOKEN_BACKSLASH=\\
TOKEN_SYMBOL_ARR=\\(->\\)
TOKEN_SYMBOL_DOT_DOT=\\(\\.\\.\\)
LOWER=[a-z][a-zA-Z0-9_]*
QUAL_LOWER=[a-z][a-zA-Z0-9_]*(\\.[a-z][a-zA-Z0-9_]*)*
UPPER=[A-Z][a-zA-Z0-9_]*
QUAL_UPPER=[A-Z][a-zA-Z0-9_]*(\\.[A-Z][a-zA-Z0-9_]*)*
SYMBOL=[!#$%&*+./<=>?@\\\^|-~]+
QUAL_SYMBOL=[!#$%&*+./<=>?@\\\^|-~]+(\\.[!#$%&*+./<=>?@\\\^|-~]+)*
OPERATOR=[:!#$%&*+./<=>?@\\\^|-~]+
LIT_CHAR='([^'\\n\\\\]|\\\\.)*'
LIT_STRING=\"([^\"\\n\\\\]|\\\\.)*\"
LIT_RAW_STRING=\"\"\"([^\"]|\"[^\"]|\"\"[^\"])*\"\"\"
LIT_INT=[0-9]+
LIT_NUMBER=[0-9]+(\\.[0-9]+)?([eE][+-]?[0-9]+)?

%%
<YYINITIAL> {
  {WHITE_SPACE}                         { return WHITE_SPACE; }

  "("                                   { return TOKEN_LEFT_PAREN; }
  ")"                                   { return TOKEN_RIGHT_PAREN; }
  "{"                                   { return TOKEN_LEFT_BRACE; }
  "}"                                   { return TOKEN_RIGHT_BRACE; }
  "["                                   { return TOKEN_LEFT_SQUARE; }
  "]"                                   { return TOKEN_RIGHT_SQUARE; }
  "<-"                                  { return TOKEN_LEFT_ARROW; }
  "->"                                  { return TOKEN_RIGHT_ARROW; }
  "=>"                                  { return TOKEN_RIGHT_FAT_ARROW; }
  ":"                                   { return TOKEN_COLON; }
  "::"                                  { return TOKEN_DOUBLE_COLON; }
  "="                                   { return TOKEN_EQUALS; }
  "|"                                   { return TOKEN_PIPE; }
  "`"                                   { return TOKEN_TICK; }
  "."                                   { return TOKEN_DOT; }
  ","                                   { return TOKEN_COMMA; }
  "_"                                   { return TOKEN_UNDERSCORE; }
  "-"                                   { return TOKEN_OPERATOR_MINUS; }
  "@"                                   { return TOKEN_OPERATOR_AT; }
  "ado"                                 { return TOKEN_LOWER_ADO; }
  "as"                                  { return TOKEN_LOWER_AS; }
  "case"                                { return TOKEN_LOWER_CASE; }
  "class"                               { return TOKEN_LOWER_CLASS; }
  "data"                                { return TOKEN_LOWER_DATA; }
  "derive"                              { return TOKEN_LOWER_DERIVE; }
  "do"                                  { return TOKEN_LOWER_DO; }
  "else"                                { return TOKEN_LOWER_ELSE; }
  "false"                               { return TOKEN_LOWER_FALSE; }
  "forall"                              { return TOKEN_FORALL; }
  "forallu"                             { return TOKEN_FORALLU; }
  "foreign"                             { return TOKEN_LOWER_FOREIGN; }
  "hiding"                              { return TOKEN_LOWER_HIDING; }
  "import"                              { return TOKEN_LOWER_IMPORT; }
  "if"                                  { return TOKEN_LOWER_IF; }
  "in"                                  { return TOKEN_LOWER_IN; }
  "infix"                               { return TOKEN_LOWER_INFIX; }
  "infixl"                              { return TOKEN_LOWER_INFIXL; }
  "infixr"                              { return TOKEN_LOWER_INFIXR; }
  "instance"                            { return TOKEN_LOWER_INSTANCE; }
  "let"                                 { return TOKEN_LOWER_LET; }
  "module"                              { return TOKEN_LOWER_MODULE; }
  "newtype"                             { return TOKEN_LOWER_NEWTYPE; }
  "nominal"                             { return TOKEN_LOWER_NOMINAL; }
  "phantom"                             { return TOKEN_LOWER_PHANTOM; }
  "of"                                  { return TOKEN_LOWER_OF; }
  "representational"                    { return TOKEN_LOWER_REPRESENTATIONAL; }
  "role"                                { return TOKEN_LOWER_ROLE; }
  "then"                                { return TOKEN_LOWER_THEN; }
  "true"                                { return TOKEN_LOWER_TRUE; }
  "type"                                { return TOKEN_LOWER_TYPE; }
  "where"                               { return TOKEN_LOWER_WHERE; }

  {TOKEN_OPERATOR_LEFT_FAT_ARROW}       { return TOKEN_OPERATOR_LEFT_FAT_ARROW; }
  {TOKEN_BACKSLASH}                     { return TOKEN_BACKSLASH; }
  {TOKEN_SYMBOL_ARR}                    { return TOKEN_SYMBOL_ARR; }
  {TOKEN_SYMBOL_DOT_DOT}                { return TOKEN_SYMBOL_DOT_DOT; }
  {LOWER}                               { return LOWER; }
  {QUAL_LOWER}                          { return QUAL_LOWER; }
  {UPPER}                               { return UPPER; }
  {QUAL_UPPER}                          { return QUAL_UPPER; }
  {SYMBOL}                              { return SYMBOL; }
  {QUAL_SYMBOL}                         { return QUAL_SYMBOL; }
  {OPERATOR}                            { return OPERATOR; }
  {LIT_CHAR}                            { return LIT_CHAR; }
  {LIT_STRING}                          { return LIT_STRING; }
  {LIT_RAW_STRING}                      { return LIT_RAW_STRING; }
  {LIT_INT}                             { return LIT_INT; }
  {LIT_NUMBER}                          { return LIT_NUMBER; }

}

[^] { return BAD_CHARACTER; }
