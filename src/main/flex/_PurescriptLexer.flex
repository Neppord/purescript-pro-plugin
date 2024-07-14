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

  public int getColumn() {
      return this.yycolumn;
  }
%}

%public
%class _PurescriptLexer
%implements FlexLexer
%function advance
%type IElementType
%column
%unicode

EOL=\R
WHITE_SPACE=\s+

OPERATOR_LEFT_FAT_ARROW=<=
BACKSLASH=\\
SYMBOL_ARR=\(->\)
SYMBOL_DOT_DOT=\(\.\.\)
LOWER=[a-z][a-zA-Z0-9_]*
UPPER=[A-Z][a-zA-Z0-9_]*
SYMBOL=\([!#$%&*+./<=>?@\^|-~]+\)
OPERATOR=[:!#$%&*+./<=>?@\^|-~]+
CHAR='([^'\\\n]|\.)*'
STRING=\"([^\"\\\n]|\.)*\"
RAW_STRING=\"\"\"([^\"]|\"[^\"]|\"\"[^\"])*\"\"\"
INT=[0-9]+
NUMBER=[0-9]+(\.[0-9]+)?([eE][+-]?[0-9]+)?

%%
<YYINITIAL> {
  {WHITE_SPACE}                   { return WHITE_SPACE; }

  "("                             { return LEFT_PAREN; }
  ")"                             { return RIGHT_PAREN; }
  "{"                             { return LEFT_BRACE; }
  "}"                             { return RIGHT_BRACE; }
  "["                             { return LEFT_SQUARE; }
  "]"                             { return RIGHT_SQUARE; }
  "<-"                            { return LEFT_ARROW; }
  "->"                            { return RIGHT_ARROW; }
  "=>"                            { return RIGHT_FAT_ARROW; }
  ":"                             { return COLON; }
  "::"                            { return DOUBLE_COLON; }
  "="                             { return EQUALS; }
  "|"                             { return PIPE; }
  "`"                             { return TICK; }
  "."                             { return DOT; }
  ","                             { return COMMA; }
  "_"                             { return UNDERSCORE; }
  "-"                             { return OPERATOR_MINUS; }
  "@"                             { return OPERATOR_AT; }
  "ado"                           { return ADO; }
  "as"                            { return AS; }
  "case"                          { return CASE; }
  "class"                         { return CLASS; }
  "data"                          { return DATA; }
  "derive"                        { return DERIVE; }
  "do"                            { return DO; }
  "else"                          { return ELSE; }
  "false"                         { return FALSE; }
  "forall"                        { return FORALL; }
  "∀"                             { return FORALLU; }
  "foreign"                       { return FOREIGN; }
  "hiding"                        { return HIDING; }
  "import"                        { return IMPORT; }
  "if"                            { return IF; }
  "in"                            { return IN; }
  "infix"                         { return INFIX; }
  "infixl"                        { return INFIXL; }
  "infixr"                        { return INFIXR; }
  "instance"                      { return INSTANCE_; }
  "let"                           { return LET; }
  "module"                        { return MODULE; }
  "newtype"                       { return NEWTYPE; }
  "nominal"                       { return NOMINAL; }
  "phantom"                       { return PHANTOM; }
  "of"                            { return OF; }
  "representational"              { return REPRESENTATIONAL; }
  "role"                          { return ROLE; }
  "then"                          { return THEN; }
  "true"                          { return TRUE; }
  "type"                          { return TYPE; }
  "where"                         { return WHERE; }
  "fixity"                        { return FIXITY; }
  "constrints"                    { return CONSTRINTS; }
  "constraints"                   { return CONSTRAINTS; }

  {OPERATOR_LEFT_FAT_ARROW}       { return OPERATOR_LEFT_FAT_ARROW; }
  {BACKSLASH}                     { return BACKSLASH; }
  {SYMBOL_ARR}                    { return SYMBOL_ARR; }
  {SYMBOL_DOT_DOT}                { return SYMBOL_DOT_DOT; }
  {LOWER}                         { return LOWER; }
  {UPPER}                         { return UPPER; }
  {SYMBOL}                        { return SYMBOL; }
  {OPERATOR}                      { return OPERATOR; }
  {CHAR}                          { return CHAR; }
  {STRING}                        { return STRING; }
  {RAW_STRING}                    { return RAW_STRING; }
  {INT}                           { return INT; }
  {NUMBER}                        { return NUMBER; }

}

[^] { return BAD_CHARACTER; }
