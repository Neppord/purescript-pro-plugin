// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen;

import com.intellij.psi.tree.IElementType;
import com.intellij.psi.PsiElement;
import com.intellij.lang.ASTNode;
import se.peopleandcode.purescriptpro.PurescriptElementType;
import se.peopleandcode.purescriptpro.stubs.ModuleHeadMixin;
import se.peopleandcode.purescriptpro.stubs.ModuleIdentifierMixin;
import se.peopleandcode.purescriptpro.PurescriptTokenType;
import se.peopleandcode.purescriptpro.gen.impl.*;

public interface PurescriptTokens {

  IElementType ACCESSOR_EXPRESSION = new PurescriptElementType("ACCESSOR_EXPRESSION");
  IElementType ADO_EXPRESSION = new PurescriptElementType("ADO_EXPRESSION");
  IElementType ALL_CONSTRUCTORS = new PurescriptElementType("ALL_CONSTRUCTORS");
  IElementType APP_TYPE = new PurescriptElementType("APP_TYPE");
  IElementType ARRAY_BINDER = new PurescriptElementType("ARRAY_BINDER");
  IElementType ARRAY_EXPRESSION = new PurescriptElementType("ARRAY_EXPRESSION");
  IElementType ARROW_SYMBOL_TYPE = new PurescriptElementType("ARROW_SYMBOL_TYPE");
  IElementType AT_EXPRESSION = new PurescriptElementType("AT_EXPRESSION");
  IElementType BACKTICK_EXPRESSION = new PurescriptElementType("BACKTICK_EXPRESSION");
  IElementType BACKTICK_OPERATOR = new PurescriptElementType("BACKTICK_OPERATOR");
  IElementType BINDER = new PurescriptElementType("BINDER");
  IElementType BINDER_STATEMENT = new PurescriptElementType("BINDER_STATEMENT");
  IElementType BOOLEAN_EXPRESSION = new PurescriptElementType("BOOLEAN_EXPRESSION");
  IElementType CALL_EXPRESSION = new PurescriptElementType("CALL_EXPRESSION");
  IElementType CASE_BODY = new PurescriptElementType("CASE_BODY");
  IElementType CASE_BRANCH = new PurescriptElementType("CASE_BRANCH");
  IElementType CASE_BRANCH_BODY = new PurescriptElementType("CASE_BRANCH_BODY");
  IElementType CASE_EXPRESSION = new PurescriptElementType("CASE_EXPRESSION");
  IElementType CASE_HEAD = new PurescriptElementType("CASE_HEAD");
  IElementType CHAR_EXPRESSION = new PurescriptElementType("CHAR_EXPRESSION");
  IElementType CLASS_DECLARATION = new PurescriptElementType("CLASS_DECLARATION");
  IElementType CLASS_EXPORT_ITEM = new PurescriptElementType("CLASS_EXPORT_ITEM");
  IElementType CLASS_IMPORT_ITEM = new PurescriptElementType("CLASS_IMPORT_ITEM");
  IElementType CLASS_SIGNATURE_DECLARATION = new PurescriptElementType("CLASS_SIGNATURE_DECLARATION");
  IElementType CONSTRAINED_TYPE = new PurescriptElementType("CONSTRAINED_TYPE");
  IElementType CONSTRAINT = new PurescriptElementType("CONSTRAINT");
  IElementType CONSTRAINTS = new PurescriptElementType("CONSTRAINTS");
  IElementType CONSTRUCTORS = new PurescriptElementType("CONSTRUCTORS");
  IElementType CONSTRUCTOR_TYPE = new PurescriptElementType("CONSTRUCTOR_TYPE");
  IElementType DATA_DECLARATION = new PurescriptElementType("DATA_DECLARATION");
  IElementType DATA_SIGNATURE_DECLARATION = new PurescriptElementType("DATA_SIGNATURE_DECLARATION");
  IElementType DECLARATION = new PurescriptElementType("DECLARATION");
  IElementType DECLARATIONS = new PurescriptElementType("DECLARATIONS");
  IElementType DERIVE_DECLARATION = new PurescriptElementType("DERIVE_DECLARATION");
  IElementType DERIVE_NEW_TYPE_DECLARATION = new PurescriptElementType("DERIVE_NEW_TYPE_DECLARATION");
  IElementType DO_BLOCK = new PurescriptElementType("DO_BLOCK");
  IElementType DO_EXPRESSION = new PurescriptElementType("DO_EXPRESSION");
  IElementType EMPTY_TYPE = new PurescriptElementType("EMPTY_TYPE");
  IElementType EXPORTS = new PurescriptElementType("EXPORTS");
  IElementType EXPORT_ITEM = new PurescriptElementType("EXPORT_ITEM");
  IElementType EXPRESSION = new PurescriptElementType("EXPRESSION");
  IElementType EXPRESSION_STATEMENT = new PurescriptElementType("EXPRESSION_STATEMENT");
  IElementType FIXITY = new PurescriptElementType("FIXITY");
  IElementType FIXITY_DECLARATION = new PurescriptElementType("FIXITY_DECLARATION");
  IElementType FORALL_TYPE = new PurescriptElementType("FORALL_TYPE");
  IElementType FOREIGN_IMPORT_DATA_DECLARATION = new PurescriptElementType("FOREIGN_IMPORT_DATA_DECLARATION");
  IElementType FOREIGN_IMPORT_DECLARATION = new PurescriptElementType("FOREIGN_IMPORT_DECLARATION");
  IElementType FOREIGN_IMPORT_KIND_DECLARATION = new PurescriptElementType("FOREIGN_IMPORT_KIND_DECLARATION");
  IElementType FUNCTION_TYPE = new PurescriptElementType("FUNCTION_TYPE");
  IElementType GUARD = new PurescriptElementType("GUARD");
  IElementType GUARDED_DECL = new PurescriptElementType("GUARDED_DECL");
  IElementType GUARDED_DECL_EXPR = new PurescriptElementType("GUARDED_DECL_EXPR");
  IElementType HINTED_TYPE = new PurescriptElementType("HINTED_TYPE");
  IElementType HOLE_EXPRESSION = new PurescriptElementType("HOLE_EXPRESSION");
  IElementType HOLE_TYPE = new PurescriptElementType("HOLE_TYPE");
  IElementType IDENTIFIER = new PurescriptElementType("IDENTIFIER");
  IElementType IF_EXPRESSION = new PurescriptElementType("IF_EXPRESSION");
  IElementType IMPORTS = new PurescriptElementType("IMPORTS");
  IElementType IMPORT_DECL = new PurescriptElementType("IMPORT_DECL");
  IElementType IMPORT_ITEM = new PurescriptElementType("IMPORT_ITEM");
  IElementType IMPORT_ITEM_LIST = new PurescriptElementType("IMPORT_ITEM_LIST");
  IElementType INSTANCE_ARGUMENTS = new PurescriptElementType("INSTANCE_ARGUMENTS");
  IElementType INSTANCE_BODY = new PurescriptElementType("INSTANCE_BODY");
  IElementType INSTANCE_DECLARATION = new PurescriptElementType("INSTANCE_DECLARATION");
  IElementType INSTANCE_HEAD = new PurescriptElementType("INSTANCE_HEAD");
  IElementType INSTANCE_NAME = new PurescriptElementType("INSTANCE_NAME");
  IElementType INT_TYPE = new PurescriptElementType("INT_TYPE");
  IElementType KINDED_TYPE = new PurescriptElementType("KINDED_TYPE");
  IElementType KIND_IMPORT_ITEM = new PurescriptElementType("KIND_IMPORT_ITEM");
  IElementType LAMBDA_EXPRESSION = new PurescriptElementType("LAMBDA_EXPRESSION");
  IElementType LET_BINDING = new PurescriptElementType("LET_BINDING");
  IElementType LET_BLOCK = new PurescriptElementType("LET_BLOCK");
  IElementType LET_EXPRESSION = new PurescriptElementType("LET_EXPRESSION");
  IElementType LET_STATEMENT = new PurescriptElementType("LET_STATEMENT");
  IElementType MINUS_EXPRESSION = new PurescriptElementType("MINUS_EXPRESSION");
  IElementType MODULE_ALIAS = new PurescriptElementType("MODULE_ALIAS");
  IElementType MODULE_BODY = new PurescriptElementType("MODULE_BODY");
  IElementType MODULE_EXPORT_ITEM = new PurescriptElementType("MODULE_EXPORT_ITEM");
  IElementType MODULE_HEAD = ModuleHeadMixin.getType("MODULE_HEAD");
  IElementType MODULE_IDENTIFIER = ModuleIdentifierMixin.getType("MODULE_IDENTIFIER");
  IElementType MODULE_REFERENCE = new PurescriptElementType("MODULE_REFERENCE");
  IElementType NAKED_BINDER_LET_BINDING = new PurescriptElementType("NAKED_BINDER_LET_BINDING");
  IElementType NEGATIVE_INT_TYPE = new PurescriptElementType("NEGATIVE_INT_TYPE");
  IElementType NEWTYPE_DECLARATION = new PurescriptElementType("NEWTYPE_DECLARATION");
  IElementType NEWTYPE_SIGNATURE_DECLARATION = new PurescriptElementType("NEWTYPE_SIGNATURE_DECLARATION");
  IElementType NO_CONSTRUCTORS = new PurescriptElementType("NO_CONSTRUCTORS");
  IElementType NUMBER_EXPRESSION = new PurescriptElementType("NUMBER_EXPRESSION");
  IElementType OP = new PurescriptElementType("OP");
  IElementType OPERATOR_EXPRESSION = new PurescriptElementType("OPERATOR_EXPRESSION");
  IElementType OPERATOR_TYPE = new PurescriptElementType("OPERATOR_TYPE");
  IElementType PARENTHESIS_EXPRESSION = new PurescriptElementType("PARENTHESIS_EXPRESSION");
  IElementType PARENTHESIS_TYPE = new PurescriptElementType("PARENTHESIS_TYPE");
  IElementType PROPER_NAME = new PurescriptElementType("PROPER_NAME");
  IElementType QUALIFIED_IDENTIFIER_EXPRESSION = new PurescriptElementType("QUALIFIED_IDENTIFIER_EXPRESSION");
  IElementType QUALIFIED_OPERATOR = new PurescriptElementType("QUALIFIED_OPERATOR");
  IElementType QUALIFIED_PROPER_NAME = new PurescriptElementType("QUALIFIED_PROPER_NAME");
  IElementType QUALIFIED_PROPER_NAME_EXPRESSION = new PurescriptElementType("QUALIFIED_PROPER_NAME_EXPRESSION");
  IElementType QUALIFIED_SYMBOL = new PurescriptElementType("QUALIFIED_SYMBOL");
  IElementType RECORD_BINDER = new PurescriptElementType("RECORD_BINDER");
  IElementType RECORD_EXPRESSION = new PurescriptElementType("RECORD_EXPRESSION");
  IElementType RECORD_TYPE = new PurescriptElementType("RECORD_TYPE");
  IElementType RECORD_UPDATE_EXPRESSION = new PurescriptElementType("RECORD_UPDATE_EXPRESSION");
  IElementType ROLE_DECLARATION = new PurescriptElementType("ROLE_DECLARATION");
  IElementType ROW_TYPE = new PurescriptElementType("ROW_TYPE");
  IElementType SOME_CONSTRUCTORS = new PurescriptElementType("SOME_CONSTRUCTORS");
  IElementType STATEMENT = new PurescriptElementType("STATEMENT");
  IElementType STRING_EXPRESSION = new PurescriptElementType("STRING_EXPRESSION");
  IElementType STRING_TYPE = new PurescriptElementType("STRING_TYPE");
  IElementType SYMBOL_EXPORT_ITEM = new PurescriptElementType("SYMBOL_EXPORT_ITEM");
  IElementType SYMBOL_EXPRESSION = new PurescriptElementType("SYMBOL_EXPRESSION");
  IElementType SYMBOL_IMPORT_ITEM = new PurescriptElementType("SYMBOL_IMPORT_ITEM");
  IElementType SYMBOL_TYPE = new PurescriptElementType("SYMBOL_TYPE");
  IElementType TYPE = new PurescriptElementType("TYPE");
  IElementType TYPE_DECLARATION = new PurescriptElementType("TYPE_DECLARATION");
  IElementType TYPE_EXPORT_ITEM = new PurescriptElementType("TYPE_EXPORT_ITEM");
  IElementType TYPE_EXPRESSION = new PurescriptElementType("TYPE_EXPRESSION");
  IElementType TYPE_HINT = new PurescriptElementType("TYPE_HINT");
  IElementType TYPE_IMPORT_ITEM = new PurescriptElementType("TYPE_IMPORT_ITEM");
  IElementType TYPE_SIGNATURE_DECLARATION = new PurescriptElementType("TYPE_SIGNATURE_DECLARATION");
  IElementType TYPE_SYMBOL_EXPORT_ITEM = new PurescriptElementType("TYPE_SYMBOL_EXPORT_ITEM");
  IElementType TYPE_SYMBOL_IMPORT_ITEM = new PurescriptElementType("TYPE_SYMBOL_IMPORT_ITEM");
  IElementType VALUE_DECLARATION = new PurescriptElementType("VALUE_DECLARATION");
  IElementType VALUE_DECLARATION_LET_BINDING = new PurescriptElementType("VALUE_DECLARATION_LET_BINDING");
  IElementType VALUE_EXPORT_ITEM = new PurescriptElementType("VALUE_EXPORT_ITEM");
  IElementType VALUE_GROUP_DECLARATION = new PurescriptElementType("VALUE_GROUP_DECLARATION");
  IElementType VALUE_IMPORT_ITEM = new PurescriptElementType("VALUE_IMPORT_ITEM");
  IElementType VALUE_SIGNATURE = new PurescriptElementType("VALUE_SIGNATURE");
  IElementType VALUE_SIGNATURE_DECLARATION = new PurescriptElementType("VALUE_SIGNATURE_DECLARATION");
  IElementType VARIABLE_TYPE = new PurescriptElementType("VARIABLE_TYPE");
  IElementType WHERE_BODY = new PurescriptElementType("WHERE_BODY");
  IElementType WILDCARD = new PurescriptElementType("WILDCARD");
  IElementType WILDCARD_EXPRESSION = new PurescriptElementType("WILDCARD_EXPRESSION");
  IElementType WILDCARD_TYPE = new PurescriptElementType("WILDCARD_TYPE");

  IElementType ADO = new PurescriptTokenType("ado");
  IElementType AS = new PurescriptTokenType("as");
  IElementType AT = new PurescriptTokenType("@");
  IElementType BACKSLASH = new PurescriptTokenType("\\\\");
  IElementType CASE = new PurescriptTokenType("case");
  IElementType CHAR = new PurescriptTokenType("CHAR");
  IElementType CLASS = new PurescriptTokenType("class");
  IElementType COLON = new PurescriptTokenType(":");
  IElementType COMMA = new PurescriptTokenType(",");
  IElementType DATA = new PurescriptTokenType("data");
  IElementType DERIVE = new PurescriptTokenType("derive");
  IElementType DO = new PurescriptTokenType("do");
  IElementType DOT = new PurescriptTokenType(".");
  IElementType DOUBLE_COLON = new PurescriptTokenType("DOUBLE_COLON");
  IElementType ELSE = new PurescriptTokenType("else");
  IElementType EQUALS = new PurescriptTokenType("=");
  IElementType FALSE = new PurescriptTokenType("false");
  IElementType FORALL = new PurescriptTokenType("forall");
  IElementType FORALLU = new PurescriptTokenType("∀");
  IElementType FOREIGN = new PurescriptTokenType("foreign");
  IElementType HIDING = new PurescriptTokenType("hiding");
  IElementType IF = new PurescriptTokenType("if");
  IElementType IMPORT = new PurescriptTokenType("import");
  IElementType IN = new PurescriptTokenType("in");
  IElementType INFIX = new PurescriptTokenType("infix");
  IElementType INFIXL = new PurescriptTokenType("infixl");
  IElementType INFIXR = new PurescriptTokenType("infixr");
  IElementType INSTANCE_ = new PurescriptTokenType("instance");
  IElementType INT = new PurescriptTokenType("INT");
  IElementType KIND = new PurescriptTokenType("kind");
  IElementType LEFT_ARROW = new PurescriptTokenType("LEFT_ARROW");
  IElementType LEFT_BRACE = new PurescriptTokenType("{");
  IElementType LEFT_FAT_ARROW = new PurescriptTokenType("LEFT_FAT_ARROW");
  IElementType LEFT_PAREN = new PurescriptTokenType("(");
  IElementType LEFT_SQUARE = new PurescriptTokenType("[");
  IElementType LET = new PurescriptTokenType("let");
  IElementType LINE_COMMENT = new PurescriptTokenType("LINE_COMMENT");
  IElementType LOWER = new PurescriptTokenType("LOWER");
  IElementType MINUS = new PurescriptTokenType("-");
  IElementType MODULE = new PurescriptTokenType("module");
  IElementType MULTI_LINE_COMMENT = new PurescriptTokenType("MULTI_LINE_COMMENT");
  IElementType NEWTYPE = new PurescriptTokenType("newtype");
  IElementType NOMINAL = new PurescriptTokenType("nominal");
  IElementType NUMBER = new PurescriptTokenType("NUMBER");
  IElementType OF = new PurescriptTokenType("of");
  IElementType OPERATOR = new PurescriptTokenType("OPERATOR");
  IElementType PHANTOM = new PurescriptTokenType("phantom");
  IElementType PIPE = new PurescriptTokenType("|");
  IElementType RAW_STRING = new PurescriptTokenType("RAW_STRING");
  IElementType REPRESENTATIONAL = new PurescriptTokenType("representational");
  IElementType RIGHT_ARROW = new PurescriptTokenType("RIGHT_ARROW");
  IElementType RIGHT_BRACE = new PurescriptTokenType("}");
  IElementType RIGHT_FAT_ARROW = new PurescriptTokenType("RIGHT_FAT_ARROW");
  IElementType RIGHT_PAREN = new PurescriptTokenType(")");
  IElementType RIGHT_SQUARE = new PurescriptTokenType("]");
  IElementType ROLE = new PurescriptTokenType("role");
  IElementType STRING = new PurescriptTokenType("STRING");
  IElementType SYMBOL = new PurescriptTokenType("SYMBOL");
  IElementType SYMBOL_ARR = new PurescriptTokenType("SYMBOL_ARR");
  IElementType SYMBOL_DOT_DOT = new PurescriptTokenType("(..)");
  IElementType THEN = new PurescriptTokenType("then");
  IElementType TICK = new PurescriptTokenType("`");
  IElementType TRUE = new PurescriptTokenType("true");
  IElementType TYPE_ = new PurescriptTokenType("type");
  IElementType UNDERSCORE = new PurescriptTokenType("_");
  IElementType UPPER = new PurescriptTokenType("UPPER");
  IElementType WHERE = new PurescriptTokenType("where");

  class Factory {
    public static PsiElement createElement(ASTNode node) {
      IElementType type = node.getElementType();
      if (type == ACCESSOR_EXPRESSION) {
        return new PurescriptAccessorExpressionImpl(node);
      }
      else if (type == ADO_EXPRESSION) {
        return new PurescriptAdoExpressionImpl(node);
      }
      else if (type == ALL_CONSTRUCTORS) {
        return new PurescriptAllConstructorsImpl(node);
      }
      else if (type == APP_TYPE) {
        return new PurescriptAppTypeImpl(node);
      }
      else if (type == ARRAY_BINDER) {
        return new PurescriptArrayBinderImpl(node);
      }
      else if (type == ARRAY_EXPRESSION) {
        return new PurescriptArrayExpressionImpl(node);
      }
      else if (type == ARROW_SYMBOL_TYPE) {
        return new PurescriptArrowSymbolTypeImpl(node);
      }
      else if (type == AT_EXPRESSION) {
        return new PurescriptAtExpressionImpl(node);
      }
      else if (type == BACKTICK_EXPRESSION) {
        return new PurescriptBacktickExpressionImpl(node);
      }
      else if (type == BACKTICK_OPERATOR) {
        return new PurescriptBacktickOperatorImpl(node);
      }
      else if (type == BINDER) {
        return new PurescriptBinderImpl(node);
      }
      else if (type == BINDER_STATEMENT) {
        return new PurescriptBinderStatementImpl(node);
      }
      else if (type == BOOLEAN_EXPRESSION) {
        return new PurescriptBooleanExpressionImpl(node);
      }
      else if (type == CALL_EXPRESSION) {
        return new PurescriptCallExpressionImpl(node);
      }
      else if (type == CASE_BODY) {
        return new PurescriptCaseBodyImpl(node);
      }
      else if (type == CASE_BRANCH) {
        return new PurescriptCaseBranchImpl(node);
      }
      else if (type == CASE_BRANCH_BODY) {
        return new PurescriptCaseBranchBodyImpl(node);
      }
      else if (type == CASE_EXPRESSION) {
        return new PurescriptCaseExpressionImpl(node);
      }
      else if (type == CASE_HEAD) {
        return new PurescriptCaseHeadImpl(node);
      }
      else if (type == CHAR_EXPRESSION) {
        return new PurescriptCharExpressionImpl(node);
      }
      else if (type == CLASS_DECLARATION) {
        return new PurescriptClassDeclarationImpl(node);
      }
      else if (type == CLASS_EXPORT_ITEM) {
        return new PurescriptClassExportItemImpl(node);
      }
      else if (type == CLASS_IMPORT_ITEM) {
        return new PurescriptClassImportItemImpl(node);
      }
      else if (type == CLASS_SIGNATURE_DECLARATION) {
        return new PurescriptClassSignatureDeclarationImpl(node);
      }
      else if (type == CONSTRAINED_TYPE) {
        return new PurescriptConstrainedTypeImpl(node);
      }
      else if (type == CONSTRAINT) {
        return new PurescriptConstraintImpl(node);
      }
      else if (type == CONSTRAINTS) {
        return new PurescriptConstraintsImpl(node);
      }
      else if (type == CONSTRUCTOR_TYPE) {
        return new PurescriptConstructorTypeImpl(node);
      }
      else if (type == DATA_DECLARATION) {
        return new PurescriptDataDeclarationImpl(node);
      }
      else if (type == DATA_SIGNATURE_DECLARATION) {
        return new PurescriptDataSignatureDeclarationImpl(node);
      }
      else if (type == DECLARATION) {
        return new PurescriptDeclarationImpl(node);
      }
      else if (type == DECLARATIONS) {
        return new PurescriptDeclarationsImpl(node);
      }
      else if (type == DERIVE_DECLARATION) {
        return new PurescriptDeriveDeclarationImpl(node);
      }
      else if (type == DERIVE_NEW_TYPE_DECLARATION) {
        return new PurescriptDeriveNewTypeDeclarationImpl(node);
      }
      else if (type == DO_BLOCK) {
        return new PurescriptDoBlockImpl(node);
      }
      else if (type == DO_EXPRESSION) {
        return new PurescriptDoExpressionImpl(node);
      }
      else if (type == EMPTY_TYPE) {
        return new PurescriptEmptyTypeImpl(node);
      }
      else if (type == EXPORTS) {
        return new PurescriptExportsImpl(node);
      }
      else if (type == EXPRESSION_STATEMENT) {
        return new PurescriptExpressionStatementImpl(node);
      }
      else if (type == FIXITY) {
        return new PurescriptFixityImpl(node);
      }
      else if (type == FIXITY_DECLARATION) {
        return new PurescriptFixityDeclarationImpl(node);
      }
      else if (type == FORALL_TYPE) {
        return new PurescriptForallTypeImpl(node);
      }
      else if (type == FOREIGN_IMPORT_DATA_DECLARATION) {
        return new PurescriptForeignImportDataDeclarationImpl(node);
      }
      else if (type == FOREIGN_IMPORT_DECLARATION) {
        return new PurescriptForeignImportDeclarationImpl(node);
      }
      else if (type == FOREIGN_IMPORT_KIND_DECLARATION) {
        return new PurescriptForeignImportKindDeclarationImpl(node);
      }
      else if (type == FUNCTION_TYPE) {
        return new PurescriptFunctionTypeImpl(node);
      }
      else if (type == GUARD) {
        return new PurescriptGuardImpl(node);
      }
      else if (type == GUARDED_DECL) {
        return new PurescriptGuardedDeclImpl(node);
      }
      else if (type == GUARDED_DECL_EXPR) {
        return new PurescriptGuardedDeclExprImpl(node);
      }
      else if (type == HINTED_TYPE) {
        return new PurescriptHintedTypeImpl(node);
      }
      else if (type == HOLE_EXPRESSION) {
        return new PurescriptHoleExpressionImpl(node);
      }
      else if (type == HOLE_TYPE) {
        return new PurescriptHoleTypeImpl(node);
      }
      else if (type == IDENTIFIER) {
        return new PurescriptIdentifierImpl(node);
      }
      else if (type == IF_EXPRESSION) {
        return new PurescriptIfExpressionImpl(node);
      }
      else if (type == IMPORTS) {
        return new PurescriptImportsImpl(node);
      }
      else if (type == IMPORT_DECL) {
        return new PurescriptImportDeclImpl(node);
      }
      else if (type == IMPORT_ITEM_LIST) {
        return new PurescriptImportItemListImpl(node);
      }
      else if (type == INSTANCE_ARGUMENTS) {
        return new PurescriptInstanceArgumentsImpl(node);
      }
      else if (type == INSTANCE_BODY) {
        return new PurescriptInstanceBodyImpl(node);
      }
      else if (type == INSTANCE_DECLARATION) {
        return new PurescriptInstanceDeclarationImpl(node);
      }
      else if (type == INSTANCE_HEAD) {
        return new PurescriptInstanceHeadImpl(node);
      }
      else if (type == INSTANCE_NAME) {
        return new PurescriptInstanceNameImpl(node);
      }
      else if (type == INT_TYPE) {
        return new PurescriptIntTypeImpl(node);
      }
      else if (type == KINDED_TYPE) {
        return new PurescriptKindedTypeImpl(node);
      }
      else if (type == KIND_IMPORT_ITEM) {
        return new PurescriptKindImportItemImpl(node);
      }
      else if (type == LAMBDA_EXPRESSION) {
        return new PurescriptLambdaExpressionImpl(node);
      }
      else if (type == LET_BLOCK) {
        return new PurescriptLetBlockImpl(node);
      }
      else if (type == LET_EXPRESSION) {
        return new PurescriptLetExpressionImpl(node);
      }
      else if (type == LET_STATEMENT) {
        return new PurescriptLetStatementImpl(node);
      }
      else if (type == MINUS_EXPRESSION) {
        return new PurescriptMinusExpressionImpl(node);
      }
      else if (type == MODULE_ALIAS) {
        return new PurescriptModuleAliasImpl(node);
      }
      else if (type == MODULE_BODY) {
        return new PurescriptModuleBodyImpl(node);
      }
      else if (type == MODULE_EXPORT_ITEM) {
        return new PurescriptModuleExportItemImpl(node);
      }
      else if (type == MODULE_HEAD) {
        return new PurescriptModuleHeadImpl(node);
      }
      else if (type == MODULE_IDENTIFIER) {
        return new PurescriptModuleIdentifierImpl(node);
      }
      else if (type == MODULE_REFERENCE) {
        return new PurescriptModuleReferenceImpl(node);
      }
      else if (type == NAKED_BINDER_LET_BINDING) {
        return new PurescriptNakedBinderLetBindingImpl(node);
      }
      else if (type == NEGATIVE_INT_TYPE) {
        return new PurescriptNegativeIntTypeImpl(node);
      }
      else if (type == NEWTYPE_DECLARATION) {
        return new PurescriptNewtypeDeclarationImpl(node);
      }
      else if (type == NEWTYPE_SIGNATURE_DECLARATION) {
        return new PurescriptNewtypeSignatureDeclarationImpl(node);
      }
      else if (type == NO_CONSTRUCTORS) {
        return new PurescriptNoConstructorsImpl(node);
      }
      else if (type == NUMBER_EXPRESSION) {
        return new PurescriptNumberExpressionImpl(node);
      }
      else if (type == OP) {
        return new PurescriptOpImpl(node);
      }
      else if (type == OPERATOR_EXPRESSION) {
        return new PurescriptOperatorExpressionImpl(node);
      }
      else if (type == OPERATOR_TYPE) {
        return new PurescriptOperatorTypeImpl(node);
      }
      else if (type == PARENTHESIS_EXPRESSION) {
        return new PurescriptParenthesisExpressionImpl(node);
      }
      else if (type == PARENTHESIS_TYPE) {
        return new PurescriptParenthesisTypeImpl(node);
      }
      else if (type == PROPER_NAME) {
        return new PurescriptProperNameImpl(node);
      }
      else if (type == QUALIFIED_IDENTIFIER_EXPRESSION) {
        return new PurescriptQualifiedIdentifierExpressionImpl(node);
      }
      else if (type == QUALIFIED_OPERATOR) {
        return new PurescriptQualifiedOperatorImpl(node);
      }
      else if (type == QUALIFIED_PROPER_NAME) {
        return new PurescriptQualifiedProperNameImpl(node);
      }
      else if (type == QUALIFIED_PROPER_NAME_EXPRESSION) {
        return new PurescriptQualifiedProperNameExpressionImpl(node);
      }
      else if (type == QUALIFIED_SYMBOL) {
        return new PurescriptQualifiedSymbolImpl(node);
      }
      else if (type == RECORD_BINDER) {
        return new PurescriptRecordBinderImpl(node);
      }
      else if (type == RECORD_EXPRESSION) {
        return new PurescriptRecordExpressionImpl(node);
      }
      else if (type == RECORD_TYPE) {
        return new PurescriptRecordTypeImpl(node);
      }
      else if (type == RECORD_UPDATE_EXPRESSION) {
        return new PurescriptRecordUpdateExpressionImpl(node);
      }
      else if (type == ROLE_DECLARATION) {
        return new PurescriptRoleDeclarationImpl(node);
      }
      else if (type == ROW_TYPE) {
        return new PurescriptRowTypeImpl(node);
      }
      else if (type == SOME_CONSTRUCTORS) {
        return new PurescriptSomeConstructorsImpl(node);
      }
      else if (type == STRING_EXPRESSION) {
        return new PurescriptStringExpressionImpl(node);
      }
      else if (type == STRING_TYPE) {
        return new PurescriptStringTypeImpl(node);
      }
      else if (type == SYMBOL_EXPORT_ITEM) {
        return new PurescriptSymbolExportItemImpl(node);
      }
      else if (type == SYMBOL_EXPRESSION) {
        return new PurescriptSymbolExpressionImpl(node);
      }
      else if (type == SYMBOL_IMPORT_ITEM) {
        return new PurescriptSymbolImportItemImpl(node);
      }
      else if (type == SYMBOL_TYPE) {
        return new PurescriptSymbolTypeImpl(node);
      }
      else if (type == TYPE_DECLARATION) {
        return new PurescriptTypeDeclarationImpl(node);
      }
      else if (type == TYPE_EXPORT_ITEM) {
        return new PurescriptTypeExportItemImpl(node);
      }
      else if (type == TYPE_EXPRESSION) {
        return new PurescriptTypeExpressionImpl(node);
      }
      else if (type == TYPE_HINT) {
        return new PurescriptTypeHintImpl(node);
      }
      else if (type == TYPE_IMPORT_ITEM) {
        return new PurescriptTypeImportItemImpl(node);
      }
      else if (type == TYPE_SIGNATURE_DECLARATION) {
        return new PurescriptTypeSignatureDeclarationImpl(node);
      }
      else if (type == TYPE_SYMBOL_EXPORT_ITEM) {
        return new PurescriptTypeSymbolExportItemImpl(node);
      }
      else if (type == TYPE_SYMBOL_IMPORT_ITEM) {
        return new PurescriptTypeSymbolImportItemImpl(node);
      }
      else if (type == VALUE_DECLARATION) {
        return new PurescriptValueDeclarationImpl(node);
      }
      else if (type == VALUE_DECLARATION_LET_BINDING) {
        return new PurescriptValueDeclarationLetBindingImpl(node);
      }
      else if (type == VALUE_EXPORT_ITEM) {
        return new PurescriptValueExportItemImpl(node);
      }
      else if (type == VALUE_GROUP_DECLARATION) {
        return new PurescriptValueGroupDeclarationImpl(node);
      }
      else if (type == VALUE_IMPORT_ITEM) {
        return new PurescriptValueImportItemImpl(node);
      }
      else if (type == VALUE_SIGNATURE) {
        return new PurescriptValueSignatureImpl(node);
      }
      else if (type == VALUE_SIGNATURE_DECLARATION) {
        return new PurescriptValueSignatureDeclarationImpl(node);
      }
      else if (type == VARIABLE_TYPE) {
        return new PurescriptVariableTypeImpl(node);
      }
      else if (type == WHERE_BODY) {
        return new PurescriptWhereBodyImpl(node);
      }
      else if (type == WILDCARD) {
        return new PurescriptWildcardImpl(node);
      }
      else if (type == WILDCARD_EXPRESSION) {
        return new PurescriptWildcardExpressionImpl(node);
      }
      else if (type == WILDCARD_TYPE) {
        return new PurescriptWildcardTypeImpl(node);
      }
      throw new AssertionError("Unknown element type: " + type);
    }
  }
}
