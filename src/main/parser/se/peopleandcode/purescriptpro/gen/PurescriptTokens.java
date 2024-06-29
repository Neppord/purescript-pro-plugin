// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen;

import com.intellij.psi.tree.IElementType;
import com.intellij.psi.PsiElement;
import com.intellij.lang.ASTNode;
import se.peopleandcode.purescriptpro.PurescriptElementType;
import se.peopleandcode.purescriptpro.PurescriptTokenType;
import se.peopleandcode.purescriptpro.gen.impl.*;

public interface PurescriptTokens {

  IElementType DATA_MEMBERS = new PurescriptElementType("DATA_MEMBERS");
  IElementType EXPORT = new PurescriptElementType("EXPORT");
  IElementType IDENT = new PurescriptElementType("IDENT");
  IElementType IMPORT = new PurescriptElementType("IMPORT");
  IElementType IMPORT_DECL = new PurescriptElementType("IMPORT_DECL");
  IElementType MODULE_HEADER = new PurescriptElementType("MODULE_HEADER");
  IElementType MODULE_NAME = new PurescriptElementType("MODULE_NAME");
  IElementType PROPER_NAME = new PurescriptElementType("PROPER_NAME");

  IElementType LIT_CHAR = new PurescriptTokenType("LIT_CHAR");
  IElementType LIT_INT = new PurescriptTokenType("LIT_INT");
  IElementType LIT_NUMBER = new PurescriptTokenType("LIT_NUMBER");
  IElementType LIT_RAW_STRING = new PurescriptTokenType("LIT_RAW_STRING");
  IElementType LIT_STRING = new PurescriptTokenType("LIT_STRING");
  IElementType LOWER = new PurescriptTokenType("LOWER");
  IElementType OPERATOR = new PurescriptTokenType("OPERATOR");
  IElementType SYMBOL = new PurescriptTokenType("SYMBOL");
  IElementType TOKEN_BACKSLASH = new PurescriptTokenType("TOKEN_BACKSLASH");
  IElementType TOKEN_COLON = new PurescriptTokenType(":");
  IElementType TOKEN_COMMA = new PurescriptTokenType(",");
  IElementType TOKEN_DOT = new PurescriptTokenType(".");
  IElementType TOKEN_DOUBLE_COLON = new PurescriptTokenType("::");
  IElementType TOKEN_EQUALS = new PurescriptTokenType("=");
  IElementType TOKEN_FORALL = new PurescriptTokenType("forall");
  IElementType TOKEN_FORALLU = new PurescriptTokenType("forallu");
  IElementType TOKEN_LEFT_ARROW = new PurescriptTokenType("<-");
  IElementType TOKEN_LEFT_BRACE = new PurescriptTokenType("{");
  IElementType TOKEN_LEFT_PAREN = new PurescriptTokenType("(");
  IElementType TOKEN_LEFT_SQUARE = new PurescriptTokenType("[");
  IElementType TOKEN_LOWER_ADO = new PurescriptTokenType("ado");
  IElementType TOKEN_LOWER_AS = new PurescriptTokenType("as");
  IElementType TOKEN_LOWER_CASE = new PurescriptTokenType("case");
  IElementType TOKEN_LOWER_CLASS = new PurescriptTokenType("class");
  IElementType TOKEN_LOWER_DATA = new PurescriptTokenType("data");
  IElementType TOKEN_LOWER_DERIVE = new PurescriptTokenType("derive");
  IElementType TOKEN_LOWER_DO = new PurescriptTokenType("do");
  IElementType TOKEN_LOWER_ELSE = new PurescriptTokenType("else");
  IElementType TOKEN_LOWER_FALSE = new PurescriptTokenType("false");
  IElementType TOKEN_LOWER_FOREIGN = new PurescriptTokenType("foreign");
  IElementType TOKEN_LOWER_HIDING = new PurescriptTokenType("hiding");
  IElementType TOKEN_LOWER_IF = new PurescriptTokenType("if");
  IElementType TOKEN_LOWER_IMPORT = new PurescriptTokenType("import");
  IElementType TOKEN_LOWER_IN = new PurescriptTokenType("in");
  IElementType TOKEN_LOWER_INFIX = new PurescriptTokenType("infix");
  IElementType TOKEN_LOWER_INFIXL = new PurescriptTokenType("infixl");
  IElementType TOKEN_LOWER_INFIXR = new PurescriptTokenType("infixr");
  IElementType TOKEN_LOWER_INSTANCE = new PurescriptTokenType("instance");
  IElementType TOKEN_LOWER_LET = new PurescriptTokenType("let");
  IElementType TOKEN_LOWER_MODULE = new PurescriptTokenType("module");
  IElementType TOKEN_LOWER_NEWTYPE = new PurescriptTokenType("newtype");
  IElementType TOKEN_LOWER_NOMINAL = new PurescriptTokenType("nominal");
  IElementType TOKEN_LOWER_OF = new PurescriptTokenType("of");
  IElementType TOKEN_LOWER_PHANTOM = new PurescriptTokenType("phantom");
  IElementType TOKEN_LOWER_REPRESENTATIONAL = new PurescriptTokenType("representational");
  IElementType TOKEN_LOWER_ROLE = new PurescriptTokenType("role");
  IElementType TOKEN_LOWER_THEN = new PurescriptTokenType("then");
  IElementType TOKEN_LOWER_TRUE = new PurescriptTokenType("true");
  IElementType TOKEN_LOWER_TYPE = new PurescriptTokenType("type");
  IElementType TOKEN_LOWER_WHERE = new PurescriptTokenType("where");
  IElementType TOKEN_OPERATOR_AT = new PurescriptTokenType("@");
  IElementType TOKEN_OPERATOR_LEFT_FAT_ARROW = new PurescriptTokenType("TOKEN_OPERATOR_LEFT_FAT_ARROW");
  IElementType TOKEN_OPERATOR_MINUS = new PurescriptTokenType("-");
  IElementType TOKEN_PIPE = new PurescriptTokenType("|");
  IElementType TOKEN_RIGHT_ARROW = new PurescriptTokenType("->");
  IElementType TOKEN_RIGHT_BRACE = new PurescriptTokenType("}");
  IElementType TOKEN_RIGHT_FAT_ARROW = new PurescriptTokenType("=>");
  IElementType TOKEN_RIGHT_PAREN = new PurescriptTokenType(")");
  IElementType TOKEN_RIGHT_SQUARE = new PurescriptTokenType("]");
  IElementType TOKEN_SYMBOL_ARR = new PurescriptTokenType("TOKEN_SYMBOL_ARR");
  IElementType TOKEN_SYMBOL_DOT_DOT = new PurescriptTokenType("TOKEN_SYMBOL_DOT_DOT");
  IElementType TOKEN_TICK = new PurescriptTokenType("`");
  IElementType TOKEN_UNDERSCORE = new PurescriptTokenType("_");
  IElementType UPPER = new PurescriptTokenType("UPPER");

  class Factory {
    public static PsiElement createElement(ASTNode node) {
      IElementType type = node.getElementType();
      if (type == DATA_MEMBERS) {
        return new PurescriptDataMembersImpl(node);
      }
      else if (type == EXPORT) {
        return new PurescriptExportImpl(node);
      }
      else if (type == IDENT) {
        return new PurescriptIdentImpl(node);
      }
      else if (type == IMPORT) {
        return new PurescriptImportImpl(node);
      }
      else if (type == IMPORT_DECL) {
        return new PurescriptImportDeclImpl(node);
      }
      else if (type == MODULE_HEADER) {
        return new PurescriptModuleHeaderImpl(node);
      }
      else if (type == MODULE_NAME) {
        return new PurescriptModuleNameImpl(node);
      }
      else if (type == PROPER_NAME) {
        return new PurescriptProperNameImpl(node);
      }
      throw new AssertionError("Unknown element type: " + type);
    }
  }
}
