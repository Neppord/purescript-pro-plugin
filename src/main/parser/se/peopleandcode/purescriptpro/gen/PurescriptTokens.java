// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen;

import com.intellij.psi.tree.IElementType;
import com.intellij.psi.PsiElement;
import com.intellij.lang.ASTNode;
import se.peopleandcode.purescriptpro.PurescriptElementType;
import se.peopleandcode.purescriptpro.imports.ClassImportItemMixin;
import se.peopleandcode.purescriptpro.module.ExportsMixin;
import se.peopleandcode.purescriptpro.imports.ImportMixin;
import se.peopleandcode.purescriptpro.imports.ImportItemsMixin;
import se.peopleandcode.purescriptpro.imports.KindImportItemMixin;
import se.peopleandcode.purescriptpro.module.ModuleExportMixin;
import se.peopleandcode.purescriptpro.module.ModuleIdentifierMixin;
import se.peopleandcode.purescriptpro.module.ModuleReferenceMixin;
import se.peopleandcode.purescriptpro.imports.SymbolImportItemMixin;
import se.peopleandcode.purescriptpro.imports.TypeImportItemMixin;
import se.peopleandcode.purescriptpro.imports.TypeSymbolImportItemMixin;
import se.peopleandcode.purescriptpro.module.ValueExportMixin;
import se.peopleandcode.purescriptpro.value.ValueGroupDeclarationMixin;
import se.peopleandcode.purescriptpro.imports.ValueImportMixin;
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
  IElementType BINDER_ATOM = new PurescriptElementType("BINDER_ATOM");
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
  IElementType CLASS_IMPORT_ITEM = ClassImportItemMixin.getType("CLASS_IMPORT_ITEM");
  IElementType CLASS_SIGNATURE_DECLARATION = new PurescriptElementType("CLASS_SIGNATURE_DECLARATION");
  IElementType CONSTRAINED_TYPE = new PurescriptElementType("CONSTRAINED_TYPE");
  IElementType CONSTRAINT = new PurescriptElementType("CONSTRAINT");
  IElementType CONSTRAINTS = new PurescriptElementType("CONSTRAINTS");
  IElementType CONSTRUCTORS = new PurescriptElementType("CONSTRUCTORS");
  IElementType CONSTRUCTOR_TYPE = new PurescriptElementType("CONSTRUCTOR_TYPE");
  IElementType DATA_DECLARATION = new PurescriptElementType("DATA_DECLARATION");
  IElementType DATA_SIGNATURE_DECLARATION = new PurescriptElementType("DATA_SIGNATURE_DECLARATION");
  IElementType DECLARATIONS = new PurescriptElementType("DECLARATIONS");
  IElementType DERIVE_DECLARATION = new PurescriptElementType("DERIVE_DECLARATION");
  IElementType DERIVE_NEW_TYPE_DECLARATION = new PurescriptElementType("DERIVE_NEW_TYPE_DECLARATION");
  IElementType DO_BLOCK = new PurescriptElementType("DO_BLOCK");
  IElementType DO_EXPRESSION = new PurescriptElementType("DO_EXPRESSION");
  IElementType EMPTY_TYPE = new PurescriptElementType("EMPTY_TYPE");
  IElementType EXPORTS = ExportsMixin.getType("EXPORTS");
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
  IElementType IMPORT_DECL = ImportMixin.getType("IMPORT_DECL");
  IElementType IMPORT_ITEMS = ImportItemsMixin.getType("IMPORT_ITEMS");
  IElementType INSTANCE_ARGUMENTS = new PurescriptElementType("INSTANCE_ARGUMENTS");
  IElementType INSTANCE_BODY = new PurescriptElementType("INSTANCE_BODY");
  IElementType INSTANCE_DECLARATION = new PurescriptElementType("INSTANCE_DECLARATION");
  IElementType INSTANCE_HEAD = new PurescriptElementType("INSTANCE_HEAD");
  IElementType INSTANCE_NAME = new PurescriptElementType("INSTANCE_NAME");
  IElementType INT_TYPE = new PurescriptElementType("INT_TYPE");
  IElementType KINDED_TYPE = new PurescriptElementType("KINDED_TYPE");
  IElementType KIND_IMPORT_ITEM = KindImportItemMixin.getType("KIND_IMPORT_ITEM");
  IElementType LAMBDA_EXPRESSION = new PurescriptElementType("LAMBDA_EXPRESSION");
  IElementType LET_BINDING = new PurescriptElementType("LET_BINDING");
  IElementType LET_BLOCK = new PurescriptElementType("LET_BLOCK");
  IElementType LET_EXPRESSION = new PurescriptElementType("LET_EXPRESSION");
  IElementType LET_STATEMENT = new PurescriptElementType("LET_STATEMENT");
  IElementType MINUS_EXPRESSION = new PurescriptElementType("MINUS_EXPRESSION");
  IElementType MODULE_ALIAS = new PurescriptElementType("MODULE_ALIAS");
  IElementType MODULE_EXPORT = ModuleExportMixin.getType("MODULE_EXPORT");
  IElementType MODULE_IDENTIFIER = ModuleIdentifierMixin.getType("MODULE_IDENTIFIER");
  IElementType MODULE_REFERENCE = ModuleReferenceMixin.getType("MODULE_REFERENCE");
  IElementType NAKED_BINDER_LET_BINDING = new PurescriptElementType("NAKED_BINDER_LET_BINDING");
  IElementType NAMED_BINDER = new PurescriptElementType("NAMED_BINDER");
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
  IElementType QUALIFICATION = new PurescriptElementType("QUALIFICATION");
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
  IElementType SYMBOL_IMPORT_ITEM = SymbolImportItemMixin.getType("SYMBOL_IMPORT_ITEM");
  IElementType SYMBOL_TYPE = new PurescriptElementType("SYMBOL_TYPE");
  IElementType TYPE = new PurescriptElementType("TYPE");
  IElementType TYPE_DECLARATION = new PurescriptElementType("TYPE_DECLARATION");
  IElementType TYPE_EXPORT_ITEM = new PurescriptElementType("TYPE_EXPORT_ITEM");
  IElementType TYPE_EXPRESSION = new PurescriptElementType("TYPE_EXPRESSION");
  IElementType TYPE_HINT = new PurescriptElementType("TYPE_HINT");
  IElementType TYPE_IMPORT_ITEM = TypeImportItemMixin.getType("TYPE_IMPORT_ITEM");
  IElementType TYPE_SIGNATURE_DECLARATION = new PurescriptElementType("TYPE_SIGNATURE_DECLARATION");
  IElementType TYPE_SYMBOL_EXPORT_ITEM = new PurescriptElementType("TYPE_SYMBOL_EXPORT_ITEM");
  IElementType TYPE_SYMBOL_IMPORT_ITEM = TypeSymbolImportItemMixin.getType("TYPE_SYMBOL_IMPORT_ITEM");
  IElementType VALUE_DECLARATION = new PurescriptElementType("VALUE_DECLARATION");
  IElementType VALUE_DECLARATION_LET_BINDING = new PurescriptElementType("VALUE_DECLARATION_LET_BINDING");
  IElementType VALUE_EXPORT = ValueExportMixin.getType("VALUE_EXPORT");
  IElementType VALUE_GROUP_DECLARATION = ValueGroupDeclarationMixin.getType("VALUE_GROUP_DECLARATION");
  IElementType VALUE_IMPORT_ITEM = ValueImportMixin.getType("VALUE_IMPORT_ITEM");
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
        return new AccessorExpressionImpl(node);
      }
      else if (type == ADO_EXPRESSION) {
        return new AdoExpressionImpl(node);
      }
      else if (type == ALL_CONSTRUCTORS) {
        return new AllConstructorsImpl(node);
      }
      else if (type == APP_TYPE) {
        return new AppTypeImpl(node);
      }
      else if (type == ARRAY_BINDER) {
        return new ArrayBinderImpl(node);
      }
      else if (type == ARRAY_EXPRESSION) {
        return new ArrayExpressionImpl(node);
      }
      else if (type == ARROW_SYMBOL_TYPE) {
        return new ArrowSymbolTypeImpl(node);
      }
      else if (type == AT_EXPRESSION) {
        return new AtExpressionImpl(node);
      }
      else if (type == BACKTICK_EXPRESSION) {
        return new BacktickExpressionImpl(node);
      }
      else if (type == BACKTICK_OPERATOR) {
        return new BacktickOperatorImpl(node);
      }
      else if (type == BINDER) {
        return new BinderImpl(node);
      }
      else if (type == BINDER_ATOM) {
        return new BinderAtomImpl(node);
      }
      else if (type == BINDER_STATEMENT) {
        return new BinderStatementImpl(node);
      }
      else if (type == BOOLEAN_EXPRESSION) {
        return new BooleanExpressionImpl(node);
      }
      else if (type == CALL_EXPRESSION) {
        return new CallExpressionImpl(node);
      }
      else if (type == CASE_BODY) {
        return new CaseBodyImpl(node);
      }
      else if (type == CASE_BRANCH) {
        return new CaseBranchImpl(node);
      }
      else if (type == CASE_BRANCH_BODY) {
        return new CaseBranchBodyImpl(node);
      }
      else if (type == CASE_EXPRESSION) {
        return new CaseExpressionImpl(node);
      }
      else if (type == CASE_HEAD) {
        return new CaseHeadImpl(node);
      }
      else if (type == CHAR_EXPRESSION) {
        return new CharExpressionImpl(node);
      }
      else if (type == CLASS_DECLARATION) {
        return new ClassDeclarationImpl(node);
      }
      else if (type == CLASS_EXPORT_ITEM) {
        return new ClassExportItemImpl(node);
      }
      else if (type == CLASS_IMPORT_ITEM) {
        return new ClassImportItemImpl(node);
      }
      else if (type == CLASS_SIGNATURE_DECLARATION) {
        return new ClassSignatureDeclarationImpl(node);
      }
      else if (type == CONSTRAINED_TYPE) {
        return new ConstrainedTypeImpl(node);
      }
      else if (type == CONSTRAINT) {
        return new ConstraintImpl(node);
      }
      else if (type == CONSTRAINTS) {
        return new ConstraintsImpl(node);
      }
      else if (type == CONSTRUCTOR_TYPE) {
        return new ConstructorTypeImpl(node);
      }
      else if (type == DATA_DECLARATION) {
        return new DataDeclarationImpl(node);
      }
      else if (type == DATA_SIGNATURE_DECLARATION) {
        return new DataSignatureDeclarationImpl(node);
      }
      else if (type == DECLARATIONS) {
        return new DeclarationsImpl(node);
      }
      else if (type == DERIVE_DECLARATION) {
        return new DeriveDeclarationImpl(node);
      }
      else if (type == DERIVE_NEW_TYPE_DECLARATION) {
        return new DeriveNewTypeDeclarationImpl(node);
      }
      else if (type == DO_BLOCK) {
        return new DoBlockImpl(node);
      }
      else if (type == DO_EXPRESSION) {
        return new DoExpressionImpl(node);
      }
      else if (type == EMPTY_TYPE) {
        return new EmptyTypeImpl(node);
      }
      else if (type == EXPORTS) {
        return new ExportsImpl(node);
      }
      else if (type == EXPRESSION_STATEMENT) {
        return new ExpressionStatementImpl(node);
      }
      else if (type == FIXITY) {
        return new FixityImpl(node);
      }
      else if (type == FIXITY_DECLARATION) {
        return new FixityDeclarationImpl(node);
      }
      else if (type == FORALL_TYPE) {
        return new ForallTypeImpl(node);
      }
      else if (type == FOREIGN_IMPORT_DATA_DECLARATION) {
        return new ForeignImportDataDeclarationImpl(node);
      }
      else if (type == FOREIGN_IMPORT_DECLARATION) {
        return new ForeignImportDeclarationImpl(node);
      }
      else if (type == FOREIGN_IMPORT_KIND_DECLARATION) {
        return new ForeignImportKindDeclarationImpl(node);
      }
      else if (type == FUNCTION_TYPE) {
        return new FunctionTypeImpl(node);
      }
      else if (type == GUARD) {
        return new GuardImpl(node);
      }
      else if (type == GUARDED_DECL) {
        return new GuardedDeclImpl(node);
      }
      else if (type == GUARDED_DECL_EXPR) {
        return new GuardedDeclExprImpl(node);
      }
      else if (type == HINTED_TYPE) {
        return new HintedTypeImpl(node);
      }
      else if (type == HOLE_EXPRESSION) {
        return new HoleExpressionImpl(node);
      }
      else if (type == HOLE_TYPE) {
        return new HoleTypeImpl(node);
      }
      else if (type == IDENTIFIER) {
        return new IdentifierImpl(node);
      }
      else if (type == IF_EXPRESSION) {
        return new IfExpressionImpl(node);
      }
      else if (type == IMPORTS) {
        return new ImportsImpl(node);
      }
      else if (type == IMPORT_DECL) {
        return new ImportDeclImpl(node);
      }
      else if (type == IMPORT_ITEMS) {
        return new ImportItemsImpl(node);
      }
      else if (type == INSTANCE_ARGUMENTS) {
        return new InstanceArgumentsImpl(node);
      }
      else if (type == INSTANCE_BODY) {
        return new InstanceBodyImpl(node);
      }
      else if (type == INSTANCE_DECLARATION) {
        return new InstanceDeclarationImpl(node);
      }
      else if (type == INSTANCE_HEAD) {
        return new InstanceHeadImpl(node);
      }
      else if (type == INSTANCE_NAME) {
        return new InstanceNameImpl(node);
      }
      else if (type == INT_TYPE) {
        return new IntTypeImpl(node);
      }
      else if (type == KINDED_TYPE) {
        return new KindedTypeImpl(node);
      }
      else if (type == KIND_IMPORT_ITEM) {
        return new KindImportItemImpl(node);
      }
      else if (type == LAMBDA_EXPRESSION) {
        return new LambdaExpressionImpl(node);
      }
      else if (type == LET_BLOCK) {
        return new LetBlockImpl(node);
      }
      else if (type == LET_EXPRESSION) {
        return new LetExpressionImpl(node);
      }
      else if (type == LET_STATEMENT) {
        return new LetStatementImpl(node);
      }
      else if (type == MINUS_EXPRESSION) {
        return new MinusExpressionImpl(node);
      }
      else if (type == MODULE_ALIAS) {
        return new ModuleAliasImpl(node);
      }
      else if (type == MODULE_EXPORT) {
        return new ModuleExportImpl(node);
      }
      else if (type == MODULE_IDENTIFIER) {
        return new ModuleIdentifierImpl(node);
      }
      else if (type == MODULE_REFERENCE) {
        return new ModuleReferenceImpl(node);
      }
      else if (type == NAKED_BINDER_LET_BINDING) {
        return new NakedBinderLetBindingImpl(node);
      }
      else if (type == NAMED_BINDER) {
        return new NamedBinderImpl(node);
      }
      else if (type == NEGATIVE_INT_TYPE) {
        return new NegativeIntTypeImpl(node);
      }
      else if (type == NEWTYPE_DECLARATION) {
        return new NewtypeDeclarationImpl(node);
      }
      else if (type == NEWTYPE_SIGNATURE_DECLARATION) {
        return new NewtypeSignatureDeclarationImpl(node);
      }
      else if (type == NO_CONSTRUCTORS) {
        return new NoConstructorsImpl(node);
      }
      else if (type == NUMBER_EXPRESSION) {
        return new NumberExpressionImpl(node);
      }
      else if (type == OP) {
        return new OpImpl(node);
      }
      else if (type == OPERATOR_EXPRESSION) {
        return new OperatorExpressionImpl(node);
      }
      else if (type == OPERATOR_TYPE) {
        return new OperatorTypeImpl(node);
      }
      else if (type == PARENTHESIS_EXPRESSION) {
        return new ParenthesisExpressionImpl(node);
      }
      else if (type == PARENTHESIS_TYPE) {
        return new ParenthesisTypeImpl(node);
      }
      else if (type == PROPER_NAME) {
        return new ProperNameImpl(node);
      }
      else if (type == QUALIFICATION) {
        return new QualificationImpl(node);
      }
      else if (type == QUALIFIED_IDENTIFIER_EXPRESSION) {
        return new QualifiedIdentifierExpressionImpl(node);
      }
      else if (type == QUALIFIED_OPERATOR) {
        return new QualifiedOperatorImpl(node);
      }
      else if (type == QUALIFIED_PROPER_NAME) {
        return new QualifiedProperNameImpl(node);
      }
      else if (type == QUALIFIED_PROPER_NAME_EXPRESSION) {
        return new QualifiedProperNameExpressionImpl(node);
      }
      else if (type == QUALIFIED_SYMBOL) {
        return new QualifiedSymbolImpl(node);
      }
      else if (type == RECORD_BINDER) {
        return new RecordBinderImpl(node);
      }
      else if (type == RECORD_EXPRESSION) {
        return new RecordExpressionImpl(node);
      }
      else if (type == RECORD_TYPE) {
        return new RecordTypeImpl(node);
      }
      else if (type == RECORD_UPDATE_EXPRESSION) {
        return new RecordUpdateExpressionImpl(node);
      }
      else if (type == ROLE_DECLARATION) {
        return new RoleDeclarationImpl(node);
      }
      else if (type == ROW_TYPE) {
        return new RowTypeImpl(node);
      }
      else if (type == SOME_CONSTRUCTORS) {
        return new SomeConstructorsImpl(node);
      }
      else if (type == STRING_EXPRESSION) {
        return new StringExpressionImpl(node);
      }
      else if (type == STRING_TYPE) {
        return new StringTypeImpl(node);
      }
      else if (type == SYMBOL_EXPORT_ITEM) {
        return new SymbolExportItemImpl(node);
      }
      else if (type == SYMBOL_EXPRESSION) {
        return new SymbolExpressionImpl(node);
      }
      else if (type == SYMBOL_IMPORT_ITEM) {
        return new SymbolImportItemImpl(node);
      }
      else if (type == SYMBOL_TYPE) {
        return new SymbolTypeImpl(node);
      }
      else if (type == TYPE_DECLARATION) {
        return new TypeDeclarationImpl(node);
      }
      else if (type == TYPE_EXPORT_ITEM) {
        return new TypeExportItemImpl(node);
      }
      else if (type == TYPE_EXPRESSION) {
        return new TypeExpressionImpl(node);
      }
      else if (type == TYPE_HINT) {
        return new TypeHintImpl(node);
      }
      else if (type == TYPE_IMPORT_ITEM) {
        return new TypeImportItemImpl(node);
      }
      else if (type == TYPE_SIGNATURE_DECLARATION) {
        return new TypeSignatureDeclarationImpl(node);
      }
      else if (type == TYPE_SYMBOL_EXPORT_ITEM) {
        return new TypeSymbolExportItemImpl(node);
      }
      else if (type == TYPE_SYMBOL_IMPORT_ITEM) {
        return new TypeSymbolImportItemImpl(node);
      }
      else if (type == VALUE_DECLARATION) {
        return new ValueDeclarationImpl(node);
      }
      else if (type == VALUE_DECLARATION_LET_BINDING) {
        return new ValueDeclarationLetBindingImpl(node);
      }
      else if (type == VALUE_EXPORT) {
        return new ValueExportImpl(node);
      }
      else if (type == VALUE_GROUP_DECLARATION) {
        return new ValueGroupDeclarationImpl(node);
      }
      else if (type == VALUE_IMPORT_ITEM) {
        return new ValueImportItemImpl(node);
      }
      else if (type == VALUE_SIGNATURE) {
        return new ValueSignatureImpl(node);
      }
      else if (type == VALUE_SIGNATURE_DECLARATION) {
        return new ValueSignatureDeclarationImpl(node);
      }
      else if (type == VARIABLE_TYPE) {
        return new VariableTypeImpl(node);
      }
      else if (type == WHERE_BODY) {
        return new WhereBodyImpl(node);
      }
      else if (type == WILDCARD) {
        return new WildcardImpl(node);
      }
      else if (type == WILDCARD_EXPRESSION) {
        return new WildcardExpressionImpl(node);
      }
      else if (type == WILDCARD_TYPE) {
        return new WildcardTypeImpl(node);
      }
      throw new AssertionError("Unknown element type: " + type);
    }
  }
}
