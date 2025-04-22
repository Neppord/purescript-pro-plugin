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

LINE_COMMENT=(--[^\n]*\n)*--[^\n]*
MULTI_LINE_COMMENT=\{-([^-{]|-[^}]|\{[^-])*(\{-([^-{]|-[^}]|\{[^-])*-*})*([^-{]|-[^}]|\{[^-])*-*}
LEFT_ARROW=<-|←
RIGHT_ARROW=->|→
LEFT_FAT_ARROW=<=|⇐
RIGHT_FAT_ARROW==>|⇒
DOUBLE_COLON=::|∷
SYMBOL_ARR=\((->|→)\)
LOWER=[\p{Ll}_][\p{L}\p{M}\p{N}_']*
UPPER=[\p{Lu}_][\p{L}\p{M}\p{N}_']*
SYMBOL=\([:!#$%&*+./<=>?@\\\^|\-~\p{S}]+\)
OPERATOR=[:!#$%&*+./<=>?@\\\^|\-~\p{S}]+
CHAR='([^'\\\n]|\\['\"\\bnrtf]|\\x[0-9a-fA-F]{1,4}|\\u[0-9a-fA-F]{4})'
RAW_STRING=\"\"\"~(\"\"\")
STRING=\"([^\"\\\n]|\\(.|\n))*\"
INT=[0-9]+
NUMBER=[0-9][0-9_]*(\.[0-9]+)?([eE][+-]?[0-9]+)?

%%
<YYINITIAL> {
  {WHITE_SPACE}              { return WHITE_SPACE; }

  "("                        { return LEFT_PAREN; }
  ")"                        { return RIGHT_PAREN; }
  "{"                        { return LEFT_BRACE; }
  "}"                        { return RIGHT_BRACE; }
  "["                        { return LEFT_SQUARE; }
  "]"                        { return RIGHT_SQUARE; }
  ":"                        { return COLON; }
  "="                        { return EQUALS; }
  "|"                        { return PIPE; }
  "`"                        { return TICK; }
  "."                        { return DOT; }
  ","                        { return COMMA; }
  "_"                        { return UNDERSCORE; }
  "\\"                       { return BACKSLASH; }
  "-"                        { return MINUS; }
  "@"                        { return AT; }
  "ado"                      { return ADO; }
  "as"                       { return AS; }
  "case"                     { return CASE; }
  "class"                    { return CLASS; }
  "kind"                     { return KIND; }
  "data"                     { return DATA; }
  "derive"                   { return DERIVE; }
  "do"                       { return DO; }
  "else"                     { return ELSE; }
  "false"                    { return FALSE; }
  "forall"                   { return FORALL; }
  "∀"                        { return FORALLU; }
  "foreign"                  { return FOREIGN; }
  "hiding"                   { return HIDING; }
  "import"                   { return IMPORT; }
  "if"                       { return IF; }
  "in"                       { return IN; }
  "infix"                    { return INFIX; }
  "infixl"                   { return INFIXL; }
  "infixr"                   { return INFIXR; }
  "instance"                 { return INSTANCE_; }
  "let"                      { return LET; }
  "module"                   { return MODULE; }
  "newtype"                  { return NEWTYPE; }
  "nominal"                  { return NOMINAL; }
  "phantom"                  { return PHANTOM; }
  "of"                       { return OF; }
  "representational"         { return REPRESENTATIONAL; }
  "role"                     { return ROLE; }
  "then"                     { return THEN; }
  "true"                     { return TRUE; }
  "type"                     { return TYPE_; }
  "where"                    { return WHERE; }
  "(..)"                     { return SYMBOL_DOT_DOT; }

  {LINE_COMMENT}             { return LINE_COMMENT; }
  {MULTI_LINE_COMMENT}       { return MULTI_LINE_COMMENT; }
  {LEFT_ARROW}               { return LEFT_ARROW; }
  {RIGHT_ARROW}              { return RIGHT_ARROW; }
  {LEFT_FAT_ARROW}           { return LEFT_FAT_ARROW; }
  {RIGHT_FAT_ARROW}          { return RIGHT_FAT_ARROW; }
  {DOUBLE_COLON}             { return DOUBLE_COLON; }
  {SYMBOL_ARR}               { return SYMBOL_ARR; }
  {LOWER}                    { return LOWER; }
  {UPPER}                    { return UPPER; }
  {SYMBOL}                   { return SYMBOL; }
  {OPERATOR}                 { return OPERATOR; }
  {CHAR}                     { return CHAR; }
  {RAW_STRING}               { return RAW_STRING; }
  {STRING}                   { return STRING; }
  {INT}                      { return INT; }
  {NUMBER}                   { return NUMBER; }

}

[^] { return BAD_CHARACTER; }
