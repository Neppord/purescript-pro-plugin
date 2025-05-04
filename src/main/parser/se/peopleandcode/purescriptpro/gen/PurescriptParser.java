// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen;

import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiBuilder.Marker;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import static se.peopleandcode.purescriptpro.parser.ParserUtil.*;
import com.intellij.psi.tree.IElementType;
import com.intellij.lang.ASTNode;
import com.intellij.psi.tree.TokenSet;
import com.intellij.lang.PsiParser;
import com.intellij.lang.LightPsiParser;

@SuppressWarnings({"SimplifiableIfStatement", "UnusedAssignment"})
public class PurescriptParser implements PsiParser, LightPsiParser {

  public ASTNode parse(IElementType root_, PsiBuilder builder_) {
    parseLight(root_, builder_);
    return builder_.getTreeBuilt();
  }

  public void parseLight(IElementType root_, PsiBuilder builder_) {
    boolean result_;
    builder_ = adapt_builder_(root_, builder_, this, EXTENDS_SETS_);
    Marker marker_ = enter_section_(builder_, 0, _COLLAPSE_, null);
    result_ = parse_root_(root_, builder_);
    exit_section_(builder_, 0, marker_, root_, result_, true, TRUE_CONDITION);
  }

  protected boolean parse_root_(IElementType root_, PsiBuilder builder_) {
    return parse_root_(root_, builder_, 0);
  }

  static boolean parse_root_(IElementType root_, PsiBuilder builder_, int level_) {
    return purescript_file(builder_, level_ + 1);
  }

  public static final TokenSet[] EXTENDS_SETS_ = new TokenSet[] {
    create_token_set_(LET_BINDING, NAKED_BINDER_LET_BINDING, VALUE_DECLARATION_LET_BINDING),
    create_token_set_(ALL_CONSTRUCTORS, CONSTRUCTORS, NO_CONSTRUCTORS, SOME_CONSTRUCTORS),
    create_token_set_(BINDER_STATEMENT, EXPRESSION_STATEMENT, LET_STATEMENT, STATEMENT),
    create_token_set_(CLASS_EXPORT_ITEM, EXPORT_ITEM, MODULE_EXPORT_ITEM, SYMBOL_EXPORT_ITEM,
      TYPE_EXPORT_ITEM, TYPE_SYMBOL_EXPORT_ITEM, VALUE_EXPORT_ITEM),
    create_token_set_(APP_TYPE, ARROW_SYMBOL_TYPE, CONSTRAINED_TYPE, CONSTRUCTOR_TYPE,
      EMPTY_TYPE, FORALL_TYPE, FUNCTION_TYPE, HINTED_TYPE,
      HOLE_TYPE, INT_TYPE, KINDED_TYPE, NEGATIVE_INT_TYPE,
      OPERATOR_TYPE, PARENTHESIS_TYPE, RECORD_TYPE, ROW_TYPE,
      STRING_TYPE, SYMBOL_TYPE, TYPE, VARIABLE_TYPE,
      WILDCARD_TYPE),
    create_token_set_(ACCESSOR_EXPRESSION, ADO_EXPRESSION, ARRAY_EXPRESSION, AT_EXPRESSION,
      BACKTICK_EXPRESSION, BOOLEAN_EXPRESSION, CALL_EXPRESSION, CASE_EXPRESSION,
      CHAR_EXPRESSION, DO_EXPRESSION, EXPRESSION, HOLE_EXPRESSION,
      IF_EXPRESSION, LAMBDA_EXPRESSION, LET_EXPRESSION, MINUS_EXPRESSION,
      NUMBER_EXPRESSION, OPERATOR_EXPRESSION, PARENTHESIS_EXPRESSION, QUALIFIED_IDENTIFIER_EXPRESSION,
      QUALIFIED_PROPER_NAME_EXPRESSION, RECORD_EXPRESSION, RECORD_UPDATE_EXPRESSION, STRING_EXPRESSION,
      SYMBOL_EXPRESSION, TYPE_EXPRESSION, WILDCARD_EXPRESSION),
  };

  /* ********************************************************** */
  // "(..)"
  public static boolean all_constructors(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "all_constructors")) return false;
    if (!nextTokenIs(builder_, SYMBOL_DOT_DOT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, SYMBOL_DOT_DOT);
    exit_section_(builder_, marker_, ALL_CONSTRUCTORS, result_);
    return result_;
  }

  /* ********************************************************** */
  // "[" (possibly_typed_binder ",")* possibly_typed_binder?  "]"
  public static boolean array_binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_binder")) return false;
    if (!nextTokenIs(builder_, LEFT_SQUARE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_SQUARE);
    result_ = result_ && array_binder_1(builder_, level_ + 1);
    result_ = result_ && array_binder_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_SQUARE);
    exit_section_(builder_, marker_, ARRAY_BINDER, result_);
    return result_;
  }

  // (possibly_typed_binder ",")*
  private static boolean array_binder_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_binder_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!array_binder_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "array_binder_1", pos_)) break;
    }
    return true;
  }

  // possibly_typed_binder ","
  private static boolean array_binder_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_binder_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = possibly_typed_binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // possibly_typed_binder?
  private static boolean array_binder_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_binder_2")) return false;
    possibly_typed_binder(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // "`" expression "`"
  public static boolean backtick_operator(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "backtick_operator")) return false;
    if (!nextTokenIs(builder_, TICK)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TICK);
    result_ = result_ && expression(builder_, level_ + 1, -1);
    result_ = result_ && consumeToken(builder_, TICK);
    exit_section_(builder_, marker_, BACKTICK_OPERATOR, result_);
    return result_;
  }

  /* ********************************************************** */
  // binder2 (binder_operator_tail)*
  public static boolean binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, BINDER, "<binder>");
    result_ = binder2(builder_, level_ + 1);
    result_ = result_ && binder_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (binder_operator_tail)*
  private static boolean binder_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!binder_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "binder_1", pos_)) break;
    }
    return true;
  }

  // (binder_operator_tail)
  private static boolean binder_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder_operator_tail(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // binder_atom+ | "-" number
  static boolean binder2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder2_0(builder_, level_ + 1);
    if (!result_) result_ = binder2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // binder_atom+
  private static boolean binder2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder_atom(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!binder_atom(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "binder2_0", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "-" number
  private static boolean binder2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MINUS);
    result_ = result_ && number(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // wildcard
  //      |   identifier ["@" binder_atom]
  //      |   qualified_proper_name
  //      |   boolean
  //      |   CHAR
  //      |   string
  //      |   number
  //      |   array_binder
  //      |   record_binder
  //      |   "(" possibly_typed_binder ")"
  static boolean binder_atom(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = wildcard(builder_, level_ + 1);
    if (!result_) result_ = binder_atom_1(builder_, level_ + 1);
    if (!result_) result_ = qualified_proper_name(builder_, level_ + 1);
    if (!result_) result_ = boolean_$(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, CHAR);
    if (!result_) result_ = string(builder_, level_ + 1);
    if (!result_) result_ = number(builder_, level_ + 1);
    if (!result_) result_ = array_binder(builder_, level_ + 1);
    if (!result_) result_ = record_binder(builder_, level_ + 1);
    if (!result_) result_ = binder_atom_9(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // identifier ["@" binder_atom]
  private static boolean binder_atom_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = identifier(builder_, level_ + 1);
    result_ = result_ && binder_atom_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["@" binder_atom]
  private static boolean binder_atom_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_1_1")) return false;
    binder_atom_1_1_0(builder_, level_ + 1);
    return true;
  }

  // "@" binder_atom
  private static boolean binder_atom_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_1_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AT);
    result_ = result_ && binder_atom(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "(" possibly_typed_binder ")"
  private static boolean binder_atom_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_9")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && possibly_typed_binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // qualified_operator binder2
  static boolean binder_operator_tail(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_operator_tail")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = qualified_operator(builder_, level_ + 1);
    pinned_ = result_; // pin = 1
    result_ = result_ && binder2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // possibly_typed_binder LEFT_ARROW expression
  public static boolean binder_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_statement")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BINDER_STATEMENT, "<binder statement>");
    result_ = possibly_typed_binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LEFT_ARROW);
    pinned_ = result_; // pin = 2
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // "," binder
  static boolean binder_tail(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_tail")) return false;
    if (!nextTokenIs(builder_, COMMA)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, COMMA);
    pinned_ = result_; // pin = 1
    result_ = result_ && binder(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // "true" | "false"
  static boolean boolean_$(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "boolean_$")) return false;
    if (!nextTokenIs(builder_, "", FALSE, TRUE)) return false;
    boolean result_;
    result_ = consumeToken(builder_, TRUE);
    if (!result_) result_ = consumeToken(builder_, FALSE);
    return result_;
  }

  /* ********************************************************** */
  // 'of'  <<block case_branch>>
  public static boolean case_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_body")) return false;
    if (!nextTokenIs(builder_, OF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_BODY, null);
    result_ = consumeToken(builder_, OF);
    pinned_ = result_; // pin = 1
    result_ = result_ && block(builder_, level_ + 1, PurescriptParser::case_branch);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // binder (binder_tail)* guarded_case
  public static boolean case_branch(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_BRANCH, "<case branch>");
    result_ = binder(builder_, level_ + 1);
    result_ = result_ && case_branch_1(builder_, level_ + 1);
    result_ = result_ && guarded_case(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (binder_tail)*
  private static boolean case_branch_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!case_branch_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "case_branch_1", pos_)) break;
    }
    return true;
  }

  // (binder_tail)
  private static boolean case_branch_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder_tail(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // RIGHT_ARROW expr_where
  public static boolean case_branch_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_body")) return false;
    if (!nextTokenIs(builder_, RIGHT_ARROW)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_BRANCH_BODY, null);
    result_ = consumeToken(builder_, RIGHT_ARROW);
    pinned_ = result_; // pin = 1
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // 'case' expression (expression_tail)*
  public static boolean case_head(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_head")) return false;
    if (!nextTokenIs(builder_, CASE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_HEAD, null);
    result_ = consumeToken(builder_, CASE);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, expression(builder_, level_ + 1, -1));
    result_ = pinned_ && case_head_2(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // (expression_tail)*
  private static boolean case_head_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_head_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!case_head_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "case_head_2", pos_)) break;
    }
    return true;
  }

  // (expression_tail)
  private static boolean case_head_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_head_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression_tail(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "class" (constraints LEFT_FAT_ARROW)* class_name_and_fun_deps
  //   ["where" <<block class_member>>]
  public static boolean class_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration")) return false;
    if (!nextTokenIs(builder_, CLASS)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CLASS);
    result_ = result_ && class_declaration_1(builder_, level_ + 1);
    result_ = result_ && class_name_and_fun_deps(builder_, level_ + 1);
    result_ = result_ && class_declaration_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, CLASS_DECLARATION, result_);
    return result_;
  }

  // (constraints LEFT_FAT_ARROW)*
  private static boolean class_declaration_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!class_declaration_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "class_declaration_1", pos_)) break;
    }
    return true;
  }

  // constraints LEFT_FAT_ARROW
  private static boolean class_declaration_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = constraints(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LEFT_FAT_ARROW);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["where" <<block class_member>>]
  private static boolean class_declaration_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration_3")) return false;
    class_declaration_3_0(builder_, level_ + 1);
    return true;
  }

  // "where" <<block class_member>>
  private static boolean class_declaration_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, WHERE);
    result_ = result_ && block(builder_, level_ + 1, PurescriptParser::class_member);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "class" proper_name
  public static boolean class_export_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_export_item")) return false;
    if (!nextTokenIs(builder_, CLASS)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CLASS);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, CLASS_EXPORT_ITEM, result_);
    return result_;
  }

  /* ********************************************************** */
  // "class" proper_name
  public static boolean class_import_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_import_item")) return false;
    if (!nextTokenIs(builder_, CLASS)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CLASS);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, CLASS_IMPORT_ITEM, result_);
    return result_;
  }

  /* ********************************************************** */
  // value_signature
  static boolean class_member(PsiBuilder builder_, int level_) {
    return value_signature(builder_, level_ + 1);
  }

  /* ********************************************************** */
  // proper_name (same_line_or_indented type_var_binding_plain)* ["|" fundep ( "," fundep)*]
  static boolean class_name_and_fun_deps(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_name_and_fun_deps")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && class_name_and_fun_deps_1(builder_, level_ + 1);
    result_ = result_ && class_name_and_fun_deps_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (same_line_or_indented type_var_binding_plain)*
  private static boolean class_name_and_fun_deps_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_name_and_fun_deps_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!class_name_and_fun_deps_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "class_name_and_fun_deps_1", pos_)) break;
    }
    return true;
  }

  // same_line_or_indented type_var_binding_plain
  private static boolean class_name_and_fun_deps_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_name_and_fun_deps_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = same_line_or_indented(builder_, level_ + 1);
    result_ = result_ && type_var_binding_plain(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["|" fundep ( "," fundep)*]
  private static boolean class_name_and_fun_deps_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_name_and_fun_deps_2")) return false;
    class_name_and_fun_deps_2_0(builder_, level_ + 1);
    return true;
  }

  // "|" fundep ( "," fundep)*
  private static boolean class_name_and_fun_deps_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_name_and_fun_deps_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PIPE);
    result_ = result_ && fundep(builder_, level_ + 1);
    result_ = result_ && class_name_and_fun_deps_2_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ( "," fundep)*
  private static boolean class_name_and_fun_deps_2_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_name_and_fun_deps_2_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!class_name_and_fun_deps_2_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "class_name_and_fun_deps_2_0_2", pos_)) break;
    }
    return true;
  }

  // "," fundep
  private static boolean class_name_and_fun_deps_2_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_name_and_fun_deps_2_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && fundep(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "class" proper_name DOUBLE_COLON type
  public static boolean class_signature_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_signature_declaration")) return false;
    if (!nextTokenIs(builder_, CLASS)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CLASS);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOUBLE_COLON);
    result_ = result_ && type(builder_, level_ + 1, -1);
    exit_section_(builder_, marker_, CLASS_SIGNATURE_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // qualified_proper_name atom_type* | "(" constraint ")"
  public static boolean constraint(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constraint")) return false;
    if (!nextTokenIs(builder_, "<constraint>", LEFT_PAREN, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CONSTRAINT, "<constraint>");
    result_ = constraint_0(builder_, level_ + 1);
    if (!result_) result_ = constraint_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // qualified_proper_name atom_type*
  private static boolean constraint_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constraint_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualified_proper_name(builder_, level_ + 1);
    result_ = result_ && constraint_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // atom_type*
  private static boolean constraint_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constraint_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type(builder_, level_ + 1, 5)) break;
      if (!empty_element_parsed_guard_(builder_, "constraint_0_1", pos_)) break;
    }
    return true;
  }

  // "(" constraint ")"
  private static boolean constraint_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constraint_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && constraint(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // constraint | "(" constraint ("," constraint)* ")"
  public static boolean constraints(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constraints")) return false;
    if (!nextTokenIs(builder_, "<constraints>", LEFT_PAREN, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CONSTRAINTS, "<constraints>");
    result_ = constraint(builder_, level_ + 1);
    if (!result_) result_ = constraints_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // "(" constraint ("," constraint)* ")"
  private static boolean constraints_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constraints_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && constraint(builder_, level_ + 1);
    result_ = result_ && constraints_1_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," constraint)*
  private static boolean constraints_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constraints_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!constraints_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "constraints_1_2", pos_)) break;
    }
    return true;
  }

  // "," constraint
  private static boolean constraints_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constraints_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && constraint(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // all_constructors | no_constructors | some_constructors
  public static boolean constructors(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constructors")) return false;
    if (!nextTokenIs(builder_, "<constructors>", LEFT_PAREN, SYMBOL_DOT_DOT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, CONSTRUCTORS, "<constructors>");
    result_ = all_constructors(builder_, level_ + 1);
    if (!result_) result_ = no_constructors(builder_, level_ + 1);
    if (!result_) result_ = some_constructors(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // proper_name (same_line_or_indented atom_type)*
  static boolean data_ctor(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_ctor")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && data_ctor_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (same_line_or_indented atom_type)*
  private static boolean data_ctor_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_ctor_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!data_ctor_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "data_ctor_1", pos_)) break;
    }
    return true;
  }

  // same_line_or_indented atom_type
  private static boolean data_ctor_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_ctor_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = same_line_or_indented(builder_, level_ + 1);
    result_ = result_ && type(builder_, level_ + 1, 5);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "data" proper_name
  //   (same_line_or_indented type_var_binding_plain)*
  //   ["=" data_ctor ("|" data_ctor )*]
  public static boolean data_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_declaration")) return false;
    if (!nextTokenIs(builder_, DATA)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DATA);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && data_declaration_2(builder_, level_ + 1);
    result_ = result_ && data_declaration_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, DATA_DECLARATION, result_);
    return result_;
  }

  // (same_line_or_indented type_var_binding_plain)*
  private static boolean data_declaration_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_declaration_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!data_declaration_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "data_declaration_2", pos_)) break;
    }
    return true;
  }

  // same_line_or_indented type_var_binding_plain
  private static boolean data_declaration_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_declaration_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = same_line_or_indented(builder_, level_ + 1);
    result_ = result_ && type_var_binding_plain(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["=" data_ctor ("|" data_ctor )*]
  private static boolean data_declaration_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_declaration_3")) return false;
    data_declaration_3_0(builder_, level_ + 1);
    return true;
  }

  // "=" data_ctor ("|" data_ctor )*
  private static boolean data_declaration_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_declaration_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, EQUALS);
    result_ = result_ && data_ctor(builder_, level_ + 1);
    result_ = result_ && data_declaration_3_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("|" data_ctor )*
  private static boolean data_declaration_3_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_declaration_3_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!data_declaration_3_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "data_declaration_3_0_2", pos_)) break;
    }
    return true;
  }

  // "|" data_ctor
  private static boolean data_declaration_3_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_declaration_3_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PIPE);
    result_ = result_ && data_ctor(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "data" proper_name type_hint
  public static boolean data_signature_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_signature_declaration")) return false;
    if (!nextTokenIs(builder_, DATA)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DATA);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, DATA_SIGNATURE_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // declaration_data
  //     | declaration_class
  //     | declaration_newtype
  //     | instance_declaration
  //     | derive_declaration
  //     | derive_new_type_declaration
  //     | <<set_name value_group_declaration>>
  //     | fixity_declaration
  //     | declaration_foreign
  //     | declaration_type
  static boolean declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = declaration_data(builder_, level_ + 1);
    if (!result_) result_ = declaration_class(builder_, level_ + 1);
    if (!result_) result_ = declaration_newtype(builder_, level_ + 1);
    if (!result_) result_ = instance_declaration(builder_, level_ + 1);
    if (!result_) result_ = derive_declaration(builder_, level_ + 1);
    if (!result_) result_ = derive_new_type_declaration(builder_, level_ + 1);
    if (!result_) result_ = set_name(builder_, level_ + 1, PurescriptParser::value_group_declaration);
    if (!result_) result_ = fixity_declaration(builder_, level_ + 1);
    if (!result_) result_ = declaration_foreign(builder_, level_ + 1);
    if (!result_) result_ = declaration_type(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // &"class"
  //     ( class_signature_declaration
  //     | class_declaration
  //     )
  static boolean declaration_class(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_class")) return false;
    if (!nextTokenIs(builder_, CLASS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = declaration_class_0(builder_, level_ + 1);
    pinned_ = result_; // pin = 1
    result_ = result_ && declaration_class_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // &"class"
  private static boolean declaration_class_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_class_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, CLASS);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // class_signature_declaration
  //     | class_declaration
  private static boolean declaration_class_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_class_1")) return false;
    boolean result_;
    result_ = class_signature_declaration(builder_, level_ + 1);
    if (!result_) result_ = class_declaration(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // &"data"
  //     ( data_signature_declaration
  //     | data_declaration
  //     )
  static boolean declaration_data(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_data")) return false;
    if (!nextTokenIs(builder_, DATA)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = declaration_data_0(builder_, level_ + 1);
    pinned_ = result_; // pin = 1
    result_ = result_ && declaration_data_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // &"data"
  private static boolean declaration_data_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_data_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, DATA);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // data_signature_declaration
  //     | data_declaration
  private static boolean declaration_data_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_data_1")) return false;
    boolean result_;
    result_ = data_signature_declaration(builder_, level_ + 1);
    if (!result_) result_ = data_declaration(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // &"foreign"
  //   ( foreign_import_declaration
  //   | foreign_import_data_declaration
  //   | foreign_import_kind_declaration
  //   )
  static boolean declaration_foreign(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_foreign")) return false;
    if (!nextTokenIs(builder_, FOREIGN)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = declaration_foreign_0(builder_, level_ + 1);
    pinned_ = result_; // pin = 1
    result_ = result_ && declaration_foreign_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // &"foreign"
  private static boolean declaration_foreign_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_foreign_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, FOREIGN);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // foreign_import_declaration
  //   | foreign_import_data_declaration
  //   | foreign_import_kind_declaration
  private static boolean declaration_foreign_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_foreign_1")) return false;
    boolean result_;
    result_ = foreign_import_declaration(builder_, level_ + 1);
    if (!result_) result_ = foreign_import_data_declaration(builder_, level_ + 1);
    if (!result_) result_ = foreign_import_kind_declaration(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // &"newtype"
  //     ( newtype_signature_declaration
  //     | newtype_declaration
  //     )
  static boolean declaration_newtype(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_newtype")) return false;
    if (!nextTokenIs(builder_, NEWTYPE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = declaration_newtype_0(builder_, level_ + 1);
    pinned_ = result_; // pin = 1
    result_ = result_ && declaration_newtype_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // &"newtype"
  private static boolean declaration_newtype_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_newtype_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, NEWTYPE);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // newtype_signature_declaration
  //     | newtype_declaration
  private static boolean declaration_newtype_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_newtype_1")) return false;
    boolean result_;
    result_ = newtype_signature_declaration(builder_, level_ + 1);
    if (!result_) result_ = newtype_declaration(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // &"type"
  //     ( role_declaration
  //     | type_declaration
  //     | type_signature_declaration
  //     )
  static boolean declaration_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_type")) return false;
    if (!nextTokenIs(builder_, TYPE_)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = declaration_type_0(builder_, level_ + 1);
    pinned_ = result_; // pin = 1
    result_ = result_ && declaration_type_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // &"type"
  private static boolean declaration_type_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_type_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = consumeToken(builder_, TYPE_);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // role_declaration
  //     | type_declaration
  //     | type_signature_declaration
  private static boolean declaration_type_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declaration_type_1")) return false;
    boolean result_;
    result_ = role_declaration(builder_, level_ + 1);
    if (!result_) result_ = type_declaration(builder_, level_ + 1);
    if (!result_) result_ = type_signature_declaration(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // (
  //     ( "else" <<on_offside>>
  //     | <<on_offside>> "else"
  //     | <<on_offside>>
  //     ) declaration
  //   )*
  public static boolean declarations(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DECLARATIONS, "<declarations>");
    while (true) {
      int pos_ = current_position_(builder_);
      if (!declarations_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "declarations", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  // ( "else" <<on_offside>>
  //     | <<on_offside>> "else"
  //     | <<on_offside>>
  //     ) declaration
  private static boolean declarations_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = declarations_0_0(builder_, level_ + 1);
    result_ = result_ && declaration(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "else" <<on_offside>>
  //     | <<on_offside>> "else"
  //     | <<on_offside>>
  private static boolean declarations_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = declarations_0_0_0(builder_, level_ + 1);
    if (!result_) result_ = declarations_0_0_1(builder_, level_ + 1);
    if (!result_) result_ = on_offside(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "else" <<on_offside>>
  private static boolean declarations_0_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations_0_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, ELSE);
    result_ = result_ && on_offside(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // <<on_offside>> "else"
  private static boolean declarations_0_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations_0_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = on_offside(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ELSE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "derive" instance_head
  public static boolean derive_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "derive_declaration")) return false;
    if (!nextTokenIs(builder_, DERIVE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, DERIVE);
    result_ = result_ && instance_head(builder_, level_ + 1);
    exit_section_(builder_, marker_, DERIVE_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // "derive" "newtype" instance_head
  public static boolean derive_new_type_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "derive_new_type_declaration")) return false;
    if (!nextTokenIs(builder_, DERIVE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, DERIVE, NEWTYPE);
    result_ = result_ && instance_head(builder_, level_ + 1);
    exit_section_(builder_, marker_, DERIVE_NEW_TYPE_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // <<block statement>>
  public static boolean do_block(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_block")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DO_BLOCK, "<do block>");
    result_ = block(builder_, level_ + 1, PurescriptParser::statement);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // value_export_item
  //   | symbol_export_item
  //   | type_export_item
  //   | type_symbol_export_item
  //   | class_export_item
  //   | module_export_item
  public static boolean export_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_item")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, EXPORT_ITEM, "<export item>");
    result_ = value_export_item(builder_, level_ + 1);
    if (!result_) result_ = symbol_export_item(builder_, level_ + 1);
    if (!result_) result_ = type_export_item(builder_, level_ + 1);
    if (!result_) result_ = type_symbol_export_item(builder_, level_ + 1);
    if (!result_) result_ = class_export_item(builder_, level_ + 1);
    if (!result_) result_ = module_export_item(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "(" <<ignore_offside (export_item ("," export_item)*) >>")"
  public static boolean exports(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports")) return false;
    if (!nextTokenIs(builder_, LEFT_PAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && ignore_offside(builder_, level_ + 1, PurescriptParser::exports_1_0);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, EXPORTS, result_);
    return result_;
  }

  // export_item ("," export_item)*
  private static boolean exports_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = export_item(builder_, level_ + 1);
    result_ = result_ && exports_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," export_item)*
  private static boolean exports_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports_1_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!exports_1_0_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "exports_1_0_1", pos_)) break;
    }
    return true;
  }

  // "," export_item
  private static boolean exports_1_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports_1_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && export_item(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expression [where_body]
  static boolean expr_where(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_where")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression(builder_, level_ + 1, -1);
    result_ = result_ && expr_where_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [where_body]
  private static boolean expr_where_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_where_1")) return false;
    where_body(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // expression
  public static boolean expression_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_statement")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, EXPRESSION_STATEMENT, "<expression statement>");
    result_ = expression(builder_, level_ + 1, -1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // ',' expression
  static boolean expression_tail(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_tail")) return false;
    if (!nextTokenIs(builder_, COMMA)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, COMMA);
    pinned_ = result_; // pin = 1
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // ( "infix"
  //   | "infixl"
  //   | "infixr"
  //   )
  //   number
  //   (qualified_identifier_expression
  //   | "type" ? qualified_proper_name_expression
  //   )
  //   "as"
  //   op
  public static boolean fixity(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fixity")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, FIXITY, "<fixity>");
    result_ = fixity_0(builder_, level_ + 1);
    result_ = result_ && number(builder_, level_ + 1);
    result_ = result_ && fixity_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, AS);
    result_ = result_ && op(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // "infix"
  //   | "infixl"
  //   | "infixr"
  private static boolean fixity_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fixity_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, INFIX);
    if (!result_) result_ = consumeToken(builder_, INFIXL);
    if (!result_) result_ = consumeToken(builder_, INFIXR);
    return result_;
  }

  // qualified_identifier_expression
  //   | "type" ? qualified_proper_name_expression
  private static boolean fixity_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fixity_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualified_identifier_expression(builder_, level_ + 1);
    if (!result_) result_ = fixity_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "type" ? qualified_proper_name_expression
  private static boolean fixity_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fixity_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = fixity_2_1_0(builder_, level_ + 1);
    result_ = result_ && qualified_proper_name_expression(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "type" ?
  private static boolean fixity_2_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fixity_2_1_0")) return false;
    consumeToken(builder_, TYPE_);
    return true;
  }

  /* ********************************************************** */
  // fixity
  public static boolean fixity_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fixity_declaration")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, FIXITY_DECLARATION, "<fixity declaration>");
    result_ = fixity(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "forall" | "∀"
  static boolean forall(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "forall")) return false;
    if (!nextTokenIs(builder_, "", FORALL, FORALLU)) return false;
    boolean result_;
    result_ = consumeToken(builder_, FORALL);
    if (!result_) result_ = consumeToken(builder_, FORALLU);
    return result_;
  }

  /* ********************************************************** */
  // "foreign" "import" "data" proper_name type_hint
  public static boolean foreign_import_data_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "foreign_import_data_declaration")) return false;
    if (!nextTokenIs(builder_, FOREIGN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, FOREIGN, IMPORT, DATA);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, FOREIGN_IMPORT_DATA_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // "foreign" "import" value_signature
  public static boolean foreign_import_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "foreign_import_declaration")) return false;
    if (!nextTokenIs(builder_, FOREIGN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, FOREIGN, IMPORT);
    result_ = result_ && value_signature(builder_, level_ + 1);
    exit_section_(builder_, marker_, FOREIGN_IMPORT_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // "foreign" "import" "kind" proper_name
  public static boolean foreign_import_kind_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "foreign_import_kind_declaration")) return false;
    if (!nextTokenIs(builder_, FOREIGN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, FOREIGN, IMPORT, KIND);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, FOREIGN_IMPORT_KIND_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // identifier* RIGHT_ARROW (same_line_or_indented identifier)+
  static boolean fundep(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fundep")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = fundep_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_ARROW);
    result_ = result_ && fundep_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // identifier*
  private static boolean fundep_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fundep_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!identifier(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "fundep_0", pos_)) break;
    }
    return true;
  }

  // (same_line_or_indented identifier)+
  private static boolean fundep_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fundep_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = fundep_2_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!fundep_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "fundep_2", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // same_line_or_indented identifier
  private static boolean fundep_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fundep_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = same_line_or_indented(builder_, level_ + 1);
    result_ = result_ && identifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "|" pattern_guard ("," pattern_guard)*
  public static boolean guard(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guard")) return false;
    if (!nextTokenIs(builder_, PIPE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, GUARD, null);
    result_ = consumeToken(builder_, PIPE);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, pattern_guard(builder_, level_ + 1));
    result_ = pinned_ && guard_2(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // ("," pattern_guard)*
  private static boolean guard_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guard_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!guard_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "guard_2", pos_)) break;
    }
    return true;
  }

  // "," pattern_guard
  private static boolean guard_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guard_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && pattern_guard(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // case_branch_body
  //   | guarded_case_expr+
  static boolean guarded_case(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_case")) return false;
    if (!nextTokenIs(builder_, "", PIPE, RIGHT_ARROW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = case_branch_body(builder_, level_ + 1);
    if (!result_) result_ = guarded_case_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // guarded_case_expr+
  private static boolean guarded_case_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_case_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = guarded_case_expr(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!guarded_case_expr(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "guarded_case_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // guard case_branch_body
  static boolean guarded_case_expr(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_case_expr")) return false;
    if (!nextTokenIs(builder_, PIPE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = guard(builder_, level_ + 1);
    result_ = result_ && case_branch_body(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // no_guard | guarded_decl_expr+
  public static boolean guarded_decl(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_decl")) return false;
    if (!nextTokenIs(builder_, "<guarded decl>", EQUALS, PIPE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, GUARDED_DECL, "<guarded decl>");
    result_ = no_guard(builder_, level_ + 1);
    if (!result_) result_ = guarded_decl_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // guarded_decl_expr+
  private static boolean guarded_decl_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_decl_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = guarded_decl_expr(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!guarded_decl_expr(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "guarded_decl_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // guard '=' expr_where
  public static boolean guarded_decl_expr(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_decl_expr")) return false;
    if (!nextTokenIs(builder_, PIPE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, GUARDED_DECL_EXPR, null);
    result_ = guard(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, EQUALS);
    pinned_ = result_; // pin = 2
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // LOWER
  //   | "as"
  //   | "hiding"
  //   | "kind"
  //   | "role"
  //   | "nominal"
  //   | "representational"
  //   | "phantom"
  public static boolean identifier(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "identifier")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IDENTIFIER, "<identifier>");
    result_ = consumeToken(builder_, LOWER);
    if (!result_) result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, HIDING);
    if (!result_) result_ = consumeToken(builder_, KIND);
    if (!result_) result_ = consumeToken(builder_, ROLE);
    if (!result_) result_ = consumeToken(builder_, NOMINAL);
    if (!result_) result_ = consumeToken(builder_, REPRESENTATIONAL);
    if (!result_) result_ = consumeToken(builder_, PHANTOM);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "import" module_reference
  //   [["hiding"] "(" import_item_ ("," import_item_)* ")"]
  //   ["as" module_alias]
  public static boolean import_decl(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl")) return false;
    if (!nextTokenIs(builder_, IMPORT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, IMPORT);
    result_ = result_ && module_reference(builder_, level_ + 1);
    result_ = result_ && import_decl_2(builder_, level_ + 1);
    result_ = result_ && import_decl_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, IMPORT_DECL, result_);
    return result_;
  }

  // [["hiding"] "(" import_item_ ("," import_item_)* ")"]
  private static boolean import_decl_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_2")) return false;
    import_decl_2_0(builder_, level_ + 1);
    return true;
  }

  // ["hiding"] "(" import_item_ ("," import_item_)* ")"
  private static boolean import_decl_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = import_decl_2_0_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && import_item_(builder_, level_ + 1);
    result_ = result_ && import_decl_2_0_3(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["hiding"]
  private static boolean import_decl_2_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_2_0_0")) return false;
    consumeToken(builder_, HIDING);
    return true;
  }

  // ("," import_item_)*
  private static boolean import_decl_2_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_2_0_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!import_decl_2_0_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "import_decl_2_0_3", pos_)) break;
    }
    return true;
  }

  // "," import_item_
  private static boolean import_decl_2_0_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_2_0_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && import_item_(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["as" module_alias]
  private static boolean import_decl_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_3")) return false;
    import_decl_3_0(builder_, level_ + 1);
    return true;
  }

  // "as" module_alias
  private static boolean import_decl_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AS);
    result_ = result_ && module_alias(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // symbol_import_item
  //      | type_import_item
  //      | type_symbol_import_item
  //      | class_import_item
  //      | kind_import_item
  //      | value_import_item
  static boolean import_item_(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_item_")) return false;
    boolean result_;
    result_ = symbol_import_item(builder_, level_ + 1);
    if (!result_) result_ = type_import_item(builder_, level_ + 1);
    if (!result_) result_ = type_symbol_import_item(builder_, level_ + 1);
    if (!result_) result_ = class_import_item(builder_, level_ + 1);
    if (!result_) result_ = kind_import_item(builder_, level_ + 1);
    if (!result_) result_ = value_import_item(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // (<<on_offside>> import_decl)+
  public static boolean imports(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "imports")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IMPORTS, "<imports>");
    result_ = imports_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!imports_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "imports", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // <<on_offside>> import_decl
  private static boolean imports_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "imports_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = on_offside(builder_, level_ + 1);
    result_ = result_ && import_decl(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (same_line_or_indented atom_type)*
  public static boolean instance_arguments(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_arguments")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_ARGUMENTS, "<instance arguments>");
    while (true) {
      int pos_ = current_position_(builder_);
      if (!instance_arguments_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "instance_arguments", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  // same_line_or_indented atom_type
  private static boolean instance_arguments_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_arguments_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = same_line_or_indented(builder_, level_ + 1);
    result_ = result_ && type(builder_, level_ + 1, 5);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "where" <<block (<<set_name value_group_declaration>>)>>
  public static boolean instance_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_body")) return false;
    if (!nextTokenIs(builder_, WHERE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_BODY, null);
    result_ = consumeToken(builder_, WHERE);
    pinned_ = result_; // pin = 1
    result_ = result_ && block(builder_, level_ + 1, PurescriptParser::instance_body_1_0);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // <<set_name value_group_declaration>>
  private static boolean instance_body_1_0(PsiBuilder builder_, int level_) {
    return set_name(builder_, level_ + 1, PurescriptParser::value_group_declaration);
  }

  /* ********************************************************** */
  // instance_head [instance_body]
  public static boolean instance_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_declaration")) return false;
    if (!nextTokenIs(builder_, INSTANCE_)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = instance_head(builder_, level_ + 1);
    result_ = result_ && instance_declaration_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, INSTANCE_DECLARATION, result_);
    return result_;
  }

  // [instance_body]
  private static boolean instance_declaration_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_declaration_1")) return false;
    instance_body(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // "instance" [identifier DOUBLE_COLON] [constraints RIGHT_FAT_ARROW] instance_name instance_arguments
  public static boolean instance_head(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head")) return false;
    if (!nextTokenIs(builder_, INSTANCE_)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_HEAD, null);
    result_ = consumeToken(builder_, INSTANCE_);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, instance_head_1(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, instance_head_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, instance_name(builder_, level_ + 1)) && result_;
    result_ = pinned_ && instance_arguments(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [identifier DOUBLE_COLON]
  private static boolean instance_head_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head_1")) return false;
    instance_head_1_0(builder_, level_ + 1);
    return true;
  }

  // identifier DOUBLE_COLON
  private static boolean instance_head_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = identifier(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOUBLE_COLON);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [constraints RIGHT_FAT_ARROW]
  private static boolean instance_head_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head_2")) return false;
    instance_head_2_0(builder_, level_ + 1);
    return true;
  }

  // constraints RIGHT_FAT_ARROW
  private static boolean instance_head_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = constraints(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_FAT_ARROW);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // qualified_proper_name
  public static boolean instance_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_name")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualified_proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, INSTANCE_NAME, result_);
    return result_;
  }

  /* ********************************************************** */
  // "kind" proper_name
  public static boolean kind_import_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "kind_import_item")) return false;
    if (!nextTokenIs(builder_, KIND)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, KIND);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, KIND_IMPORT_ITEM, result_);
    return result_;
  }

  /* ********************************************************** */
  // LOWER
  //     | STRING
  //     | RAW_STRING
  //     | 'ado'
  //     | 'as'
  //     | 'case'
  //     | 'class'
  //     | 'data'
  //     | 'derive'
  //     | 'do'
  //     | 'else'
  //     | 'false'
  //     | 'forall'
  //     | 'foreign'
  //     | 'hiding'
  //     | 'import'
  //     | 'if'
  //     | 'in'
  //     | 'infix'
  //     | 'infixl'
  //     | 'infixr'
  //     | 'instance'
  //     | 'let'
  //     | 'module'
  //     | 'newtype'
  //     | 'nominal'
  //     | 'of'
  //     | 'phantom'
  //     | 'representational'
  //     | 'role'
  //     | 'then'
  //     | 'true'
  //     | 'type'
  //     | 'where'
  //     | 'kind'
  static boolean label(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "label")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LOWER);
    if (!result_) result_ = consumeToken(builder_, STRING);
    if (!result_) result_ = consumeToken(builder_, RAW_STRING);
    if (!result_) result_ = consumeToken(builder_, ADO);
    if (!result_) result_ = consumeToken(builder_, AS);
    if (!result_) result_ = consumeToken(builder_, CASE);
    if (!result_) result_ = consumeToken(builder_, CLASS);
    if (!result_) result_ = consumeToken(builder_, DATA);
    if (!result_) result_ = consumeToken(builder_, DERIVE);
    if (!result_) result_ = consumeToken(builder_, DO);
    if (!result_) result_ = consumeToken(builder_, ELSE);
    if (!result_) result_ = consumeToken(builder_, FALSE);
    if (!result_) result_ = consumeToken(builder_, FORALL);
    if (!result_) result_ = consumeToken(builder_, FOREIGN);
    if (!result_) result_ = consumeToken(builder_, HIDING);
    if (!result_) result_ = consumeToken(builder_, IMPORT);
    if (!result_) result_ = consumeToken(builder_, IF);
    if (!result_) result_ = consumeToken(builder_, IN);
    if (!result_) result_ = consumeToken(builder_, INFIX);
    if (!result_) result_ = consumeToken(builder_, INFIXL);
    if (!result_) result_ = consumeToken(builder_, INFIXR);
    if (!result_) result_ = consumeToken(builder_, INSTANCE_);
    if (!result_) result_ = consumeToken(builder_, LET);
    if (!result_) result_ = consumeToken(builder_, MODULE);
    if (!result_) result_ = consumeToken(builder_, NEWTYPE);
    if (!result_) result_ = consumeToken(builder_, NOMINAL);
    if (!result_) result_ = consumeToken(builder_, OF);
    if (!result_) result_ = consumeToken(builder_, PHANTOM);
    if (!result_) result_ = consumeToken(builder_, REPRESENTATIONAL);
    if (!result_) result_ = consumeToken(builder_, ROLE);
    if (!result_) result_ = consumeToken(builder_, THEN);
    if (!result_) result_ = consumeToken(builder_, TRUE);
    if (!result_) result_ = consumeToken(builder_, TYPE_);
    if (!result_) result_ = consumeToken(builder_, WHERE);
    if (!result_) result_ = consumeToken(builder_, KIND);
    return result_;
  }

  /* ********************************************************** */
  // value_declaration_let_binding
  //   | naked_binder_let_binding
  public static boolean let_binding(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_binding")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, LET_BINDING, "<let binding>");
    result_ = value_declaration_let_binding(builder_, level_ + 1);
    if (!result_) result_ = naked_binder_let_binding(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // <<block let_binding>>
  public static boolean let_block(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_block")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, LET_BLOCK, "<let block>");
    result_ = block(builder_, level_ + 1, PurescriptParser::let_binding);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "let" let_block
  public static boolean let_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_statement")) return false;
    if (!nextTokenIs(builder_, LET)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, LET_STATEMENT, null);
    result_ = consumeToken(builder_, LET);
    pinned_ = result_; // pin = 1
    result_ = result_ && let_block(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // module_name
  public static boolean module_alias(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_alias")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = module_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, MODULE_ALIAS, result_);
    return result_;
  }

  /* ********************************************************** */
  // << set_offside declarations >>
  public static boolean module_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_body")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MODULE_BODY, "<module body>");
    result_ = set_offside(builder_, level_ + 1, PurescriptParser::declarations);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "module" module_reference
  public static boolean module_export_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_export_item")) return false;
    if (!nextTokenIs(builder_, MODULE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MODULE);
    result_ = result_ && module_reference(builder_, level_ + 1);
    exit_section_(builder_, marker_, MODULE_EXPORT_ITEM, result_);
    return result_;
  }

  /* ********************************************************** */
  // "module" module_identifier [exports] "where" <<set_offside [imports]>>
  public static boolean module_head(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_head")) return false;
    if (!nextTokenIs(builder_, MODULE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, MODULE);
    result_ = result_ && module_identifier(builder_, level_ + 1);
    result_ = result_ && module_head_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, WHERE);
    result_ = result_ && set_offside(builder_, level_ + 1, PurescriptParser::module_head_4_0);
    exit_section_(builder_, marker_, MODULE_HEAD, result_);
    return result_;
  }

  // [exports]
  private static boolean module_head_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_head_2")) return false;
    exports(builder_, level_ + 1);
    return true;
  }

  // [imports]
  private static boolean module_head_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_head_4_0")) return false;
    imports(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // module_name
  public static boolean module_identifier(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_identifier")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = module_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, MODULE_IDENTIFIER, result_);
    return result_;
  }

  /* ********************************************************** */
  // UPPER ("." UPPER)*
  static boolean module_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_name")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, UPPER);
    result_ = result_ && module_name_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("." UPPER)*
  private static boolean module_name_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_name_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!module_name_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "module_name_1", pos_)) break;
    }
    return true;
  }

  // "." UPPER
  private static boolean module_name_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_name_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, DOT, UPPER);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // module_name
  public static boolean module_reference(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_reference")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = module_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, MODULE_REFERENCE, result_);
    return result_;
  }

  /* ********************************************************** */
  // binder '=' expr_where
  static boolean naked_binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "naked_binder")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, EQUALS);
    pinned_ = result_; // pin = 2
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // naked_binder
  public static boolean naked_binder_let_binding(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "naked_binder_let_binding")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, NAKED_BINDER_LET_BINDING, "<naked binder let binding>");
    result_ = naked_binder(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "=" proper_name atom_type
  static boolean newtype_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "newtype_body")) return false;
    if (!nextTokenIs(builder_, EQUALS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, EQUALS);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, proper_name(builder_, level_ + 1));
    result_ = pinned_ && type(builder_, level_ + 1, 5) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // "newtype" proper_name type_var_binding_plain* newtype_body
  public static boolean newtype_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "newtype_declaration")) return false;
    if (!nextTokenIs(builder_, NEWTYPE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NEWTYPE);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && newtype_declaration_2(builder_, level_ + 1);
    result_ = result_ && newtype_body(builder_, level_ + 1);
    exit_section_(builder_, marker_, NEWTYPE_DECLARATION, result_);
    return result_;
  }

  // type_var_binding_plain*
  private static boolean newtype_declaration_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "newtype_declaration_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_var_binding_plain(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "newtype_declaration_2", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // "newtype" proper_name type_hint
  public static boolean newtype_signature_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "newtype_signature_declaration")) return false;
    if (!nextTokenIs(builder_, NEWTYPE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, NEWTYPE);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, NEWTYPE_SIGNATURE_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // "(" ")"
  public static boolean no_constructors(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "no_constructors")) return false;
    if (!nextTokenIs(builder_, LEFT_PAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, LEFT_PAREN, RIGHT_PAREN);
    exit_section_(builder_, marker_, NO_CONSTRUCTORS, result_);
    return result_;
  }

  /* ********************************************************** */
  // '=' expr_where
  static boolean no_guard(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "no_guard")) return false;
    if (!nextTokenIs(builder_, EQUALS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, EQUALS);
    pinned_ = result_; // pin = 1
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // INT | NUMBER
  static boolean number(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "number")) return false;
    if (!nextTokenIs(builder_, "", INT, NUMBER)) return false;
    boolean result_;
    result_ = consumeToken(builder_, INT);
    if (!result_) result_ = consumeToken(builder_, NUMBER);
    return result_;
  }

  /* ********************************************************** */
  // OPERATOR | LEFT_FAT_ARROW | '-' | ':'
  public static boolean op(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "op")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, OP, "<op>");
    result_ = consumeToken(builder_, OPERATOR);
    if (!result_) result_ = consumeToken(builder_, LEFT_FAT_ARROW);
    if (!result_) result_ = consumeToken(builder_, MINUS);
    if (!result_) result_ = consumeToken(builder_, COLON);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // [binder LEFT_ARROW] expression
  static boolean pattern_guard(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "pattern_guard")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = pattern_guard_0(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [binder LEFT_ARROW]
  private static boolean pattern_guard_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "pattern_guard_0")) return false;
    pattern_guard_0_0(builder_, level_ + 1);
    return true;
  }

  // binder LEFT_ARROW
  private static boolean pattern_guard_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "pattern_guard_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, LEFT_ARROW);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // binder [type_hint]
  static boolean possibly_typed_binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "possibly_typed_binder")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder(builder_, level_ + 1);
    result_ = result_ && possibly_typed_binder_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_hint]
  private static boolean possibly_typed_binder_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "possibly_typed_binder_1")) return false;
    type_hint(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // UPPER
  public static boolean proper_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proper_name")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, UPPER);
    exit_section_(builder_, marker_, PROPER_NAME, result_);
    return result_;
  }

  /* ********************************************************** */
  // module_head module_body
  static boolean purescript_file(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "purescript_file")) return false;
    if (!nextTokenIs(builder_, MODULE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = module_head(builder_, level_ + 1);
    result_ = result_ && module_body(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (UPPER "." )+
  public static boolean qualification(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualification")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualification_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!qualification_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qualification", pos_)) break;
    }
    exit_section_(builder_, marker_, QUALIFICATION, result_);
    return result_;
  }

  // UPPER "."
  private static boolean qualification_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualification_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, UPPER, DOT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // qualification? op
  public static boolean qualified_operator(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_operator")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUALIFIED_OPERATOR, "<qualified operator>");
    result_ = qualified_operator_0(builder_, level_ + 1);
    result_ = result_ && op(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // qualification?
  private static boolean qualified_operator_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_operator_0")) return false;
    qualification(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // qualification? proper_name
  public static boolean qualified_proper_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_proper_name")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualified_proper_name_0(builder_, level_ + 1);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, QUALIFIED_PROPER_NAME, result_);
    return result_;
  }

  // qualification?
  private static boolean qualified_proper_name_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_proper_name_0")) return false;
    qualification(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // qualification? symbol
  public static boolean qualified_symbol(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_symbol")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUALIFIED_SYMBOL, "<qualified symbol>");
    result_ = qualified_symbol_0(builder_, level_ + 1);
    result_ = result_ && symbol(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // qualification?
  private static boolean qualified_symbol_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_symbol_0")) return false;
    qualification(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // "{" (record_item_binder ",")* record_item_binder? "}"
  public static boolean record_binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder")) return false;
    if (!nextTokenIs(builder_, LEFT_BRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_BRACE);
    result_ = result_ && record_binder_1(builder_, level_ + 1);
    result_ = result_ && record_binder_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_BRACE);
    exit_section_(builder_, marker_, RECORD_BINDER, result_);
    return result_;
  }

  // (record_item_binder ",")*
  private static boolean record_binder_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!record_binder_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "record_binder_1", pos_)) break;
    }
    return true;
  }

  // record_item_binder ","
  private static boolean record_binder_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_item_binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // record_item_binder?
  private static boolean record_binder_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder_2")) return false;
    record_item_binder(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // label [('=' | ':') possibly_typed_binder]
  static boolean record_item_binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_item_binder")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = label(builder_, level_ + 1);
    result_ = result_ && record_item_binder_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [('=' | ':') possibly_typed_binder]
  private static boolean record_item_binder_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_item_binder_1")) return false;
    record_item_binder_1_0(builder_, level_ + 1);
    return true;
  }

  // ('=' | ':') possibly_typed_binder
  private static boolean record_item_binder_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_item_binder_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_item_binder_1_0_0(builder_, level_ + 1);
    result_ = result_ && possibly_typed_binder(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '=' | ':'
  private static boolean record_item_binder_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_item_binder_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, EQUALS);
    if (!result_) result_ = consumeToken(builder_, COLON);
    return result_;
  }

  /* ********************************************************** */
  // label [("=" | ":") expression]
  static boolean record_label(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_label")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = label(builder_, level_ + 1);
    result_ = result_ && record_label_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [("=" | ":") expression]
  private static boolean record_label_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_label_1")) return false;
    record_label_1_0(builder_, level_ + 1);
    return true;
  }

  // ("=" | ":") expression
  private static boolean record_label_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_label_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_label_1_0_0(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "=" | ":"
  private static boolean record_label_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_label_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, EQUALS);
    if (!result_) result_ = consumeToken(builder_, COLON);
    return result_;
  }

  /* ********************************************************** */
  // "{" record_update_or_lable ("," record_update_or_lable)* "}"
  static boolean record_update(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update")) return false;
    if (!nextTokenIs(builder_, LEFT_BRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_BRACE);
    result_ = result_ && record_update_or_lable(builder_, level_ + 1);
    result_ = result_ && record_update_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," record_update_or_lable)*
  private static boolean record_update_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!record_update_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "record_update_2", pos_)) break;
    }
    return true;
  }

  // "," record_update_or_lable
  private static boolean record_update_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && record_update_or_lable(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // label ("=" expression | "{" record_update_item ("," record_update_item)* "}")
  static boolean record_update_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_item")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = label(builder_, level_ + 1);
    result_ = result_ && record_update_item_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "=" expression | "{" record_update_item ("," record_update_item)* "}"
  private static boolean record_update_item_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_item_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_update_item_1_0(builder_, level_ + 1);
    if (!result_) result_ = record_update_item_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "=" expression
  private static boolean record_update_item_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_item_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, EQUALS);
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "{" record_update_item ("," record_update_item)* "}"
  private static boolean record_update_item_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_item_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_BRACE);
    result_ = result_ && record_update_item(builder_, level_ + 1);
    result_ = result_ && record_update_item_1_1_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," record_update_item)*
  private static boolean record_update_item_1_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_item_1_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!record_update_item_1_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "record_update_item_1_1_2", pos_)) break;
    }
    return true;
  }

  // "," record_update_item
  private static boolean record_update_item_1_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_item_1_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && record_update_item(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // label
  //   [ (":" | "=") expression
  //   | "{" record_update_item ("," record_update_item)* "}"
  //   ]
  static boolean record_update_or_lable(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = label(builder_, level_ + 1);
    result_ = result_ && record_update_or_lable_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [ (":" | "=") expression
  //   | "{" record_update_item ("," record_update_item)* "}"
  //   ]
  private static boolean record_update_or_lable_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1")) return false;
    record_update_or_lable_1_0(builder_, level_ + 1);
    return true;
  }

  // (":" | "=") expression
  //   | "{" record_update_item ("," record_update_item)* "}"
  private static boolean record_update_or_lable_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_update_or_lable_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = record_update_or_lable_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (":" | "=") expression
  private static boolean record_update_or_lable_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_update_or_lable_1_0_0_0(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ":" | "="
  private static boolean record_update_or_lable_1_0_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, COLON);
    if (!result_) result_ = consumeToken(builder_, EQUALS);
    return result_;
  }

  // "{" record_update_item ("," record_update_item)* "}"
  private static boolean record_update_or_lable_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_BRACE);
    result_ = result_ && record_update_item(builder_, level_ + 1);
    result_ = result_ && record_update_or_lable_1_0_1_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," record_update_item)*
  private static boolean record_update_or_lable_1_0_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!record_update_or_lable_1_0_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "record_update_or_lable_1_0_1_2", pos_)) break;
    }
    return true;
  }

  // "," record_update_item
  private static boolean record_update_or_lable_1_0_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && record_update_item(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // 'nominal' | 'representational' | 'phantom'
  static boolean role(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "role")) return false;
    boolean result_;
    result_ = consumeToken(builder_, NOMINAL);
    if (!result_) result_ = consumeToken(builder_, REPRESENTATIONAL);
    if (!result_) result_ = consumeToken(builder_, PHANTOM);
    return result_;
  }

  /* ********************************************************** */
  // "type" "role" proper_name role+
  public static boolean role_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "role_declaration")) return false;
    if (!nextTokenIs(builder_, TYPE_)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TYPE_, ROLE);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && role_declaration_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, ROLE_DECLARATION, result_);
    return result_;
  }

  // role+
  private static boolean role_declaration_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "role_declaration_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = role(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!role(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "role_declaration_3", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (row_label ',')* row_label? ['|' type]
  static boolean row(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = row_0(builder_, level_ + 1);
    result_ = result_ && row_1(builder_, level_ + 1);
    result_ = result_ && row_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (row_label ',')*
  private static boolean row_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!row_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "row_0", pos_)) break;
    }
    return true;
  }

  // row_label ','
  private static boolean row_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = row_label(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // row_label?
  private static boolean row_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row_1")) return false;
    row_label(builder_, level_ + 1);
    return true;
  }

  // ['|' type]
  private static boolean row_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row_2")) return false;
    row_2_0(builder_, level_ + 1);
    return true;
  }

  // '|' type
  private static boolean row_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, PIPE);
    result_ = result_ && type(builder_, level_ + 1, -1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // label type_hint
  static boolean row_label(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row_label")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = label(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // <<check_offside>>
  static boolean same_line_or_indented(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "same_line_or_indented")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null, "<same line or indented>");
    result_ = check_offside(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "(" proper_name ("," proper_name )* ")"
  public static boolean some_constructors(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "some_constructors")) return false;
    if (!nextTokenIs(builder_, LEFT_PAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && some_constructors_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, SOME_CONSTRUCTORS, result_);
    return result_;
  }

  // ("," proper_name )*
  private static boolean some_constructors_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "some_constructors_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!some_constructors_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "some_constructors_2", pos_)) break;
    }
    return true;
  }

  // "," proper_name
  private static boolean some_constructors_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "some_constructors_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, COMMA);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // let_statement | binder_statement | expression_statement
  public static boolean statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "statement")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, STATEMENT, "<statement>");
    result_ = let_statement(builder_, level_ + 1);
    if (!result_) result_ = binder_statement(builder_, level_ + 1);
    if (!result_) result_ = expression_statement(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // RAW_STRING | STRING
  static boolean string(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string")) return false;
    if (!nextTokenIs(builder_, "", RAW_STRING, STRING)) return false;
    boolean result_;
    result_ = consumeToken(builder_, RAW_STRING);
    if (!result_) result_ = consumeToken(builder_, STRING);
    return result_;
  }

  /* ********************************************************** */
  // SYMBOL | "(..)"
  static boolean symbol(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol")) return false;
    if (!nextTokenIs(builder_, "", SYMBOL, SYMBOL_DOT_DOT)) return false;
    boolean result_;
    result_ = consumeToken(builder_, SYMBOL);
    if (!result_) result_ = consumeToken(builder_, SYMBOL_DOT_DOT);
    return result_;
  }

  /* ********************************************************** */
  // symbol
  public static boolean symbol_export_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol_export_item")) return false;
    if (!nextTokenIs(builder_, "<symbol export item>", SYMBOL, SYMBOL_DOT_DOT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, SYMBOL_EXPORT_ITEM, "<symbol export item>");
    result_ = symbol(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // symbol
  public static boolean symbol_import_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol_import_item")) return false;
    if (!nextTokenIs(builder_, "<symbol import item>", SYMBOL, SYMBOL_DOT_DOT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, SYMBOL_IMPORT_ITEM, "<symbol import item>");
    result_ = symbol(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "type" proper_name type_var_binding_plain* "=" (type | proper_name atom_type)
  public static boolean type_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_declaration")) return false;
    if (!nextTokenIs(builder_, TYPE_)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TYPE_);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && type_declaration_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, EQUALS);
    result_ = result_ && type_declaration_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, TYPE_DECLARATION, result_);
    return result_;
  }

  // type_var_binding_plain*
  private static boolean type_declaration_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_declaration_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_var_binding_plain(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type_declaration_2", pos_)) break;
    }
    return true;
  }

  // type | proper_name atom_type
  private static boolean type_declaration_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_declaration_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type(builder_, level_ + 1, -1);
    if (!result_) result_ = type_declaration_4_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // proper_name atom_type
  private static boolean type_declaration_4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_declaration_4_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && type(builder_, level_ + 1, 5);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // proper_name [constructors]
  public static boolean type_export_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_export_item")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && type_export_item_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, TYPE_EXPORT_ITEM, result_);
    return result_;
  }

  // [constructors]
  private static boolean type_export_item_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_export_item_1")) return false;
    constructors(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // DOUBLE_COLON type
  public static boolean type_hint(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_hint")) return false;
    if (!nextTokenIs(builder_, DOUBLE_COLON)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, TYPE_HINT, null);
    result_ = consumeToken(builder_, DOUBLE_COLON);
    pinned_ = result_; // pin = 1
    result_ = result_ && type(builder_, level_ + 1, -1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // proper_name [constructors]
  public static boolean type_import_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_import_item")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && type_import_item_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, TYPE_IMPORT_ITEM, result_);
    return result_;
  }

  // [constructors]
  private static boolean type_import_item_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_import_item_1")) return false;
    constructors(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // '_'
  //     | qualified_proper_name
  //     | qualified_symbol
  //     | INT
  //     | hole_type
  //     | '{' row '}'
  //     | '(' row ')'
  //     | '(' forall_type ')'
  //     | '(' type_kinded_atom type_hint ')'
  static boolean type_kinded_atom(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, UNDERSCORE);
    if (!result_) result_ = qualified_proper_name(builder_, level_ + 1);
    if (!result_) result_ = qualified_symbol(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, INT);
    if (!result_) result_ = hole_type(builder_, level_ + 1);
    if (!result_) result_ = type_kinded_atom_5(builder_, level_ + 1);
    if (!result_) result_ = type_kinded_atom_6(builder_, level_ + 1);
    if (!result_) result_ = type_kinded_atom_7(builder_, level_ + 1);
    if (!result_) result_ = type_kinded_atom_8(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '{' row '}'
  private static boolean type_kinded_atom_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_BRACE);
    result_ = result_ && row(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' row ')'
  private static boolean type_kinded_atom_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && row(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' forall_type ')'
  private static boolean type_kinded_atom_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && forall_type(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' type_kinded_atom type_hint ')'
  private static boolean type_kinded_atom_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && type_kinded_atom(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "type" proper_name type_hint
  public static boolean type_signature_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_signature_declaration")) return false;
    if (!nextTokenIs(builder_, TYPE_)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TYPE_);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, TYPE_SIGNATURE_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // "type" symbol
  public static boolean type_symbol_export_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_symbol_export_item")) return false;
    if (!nextTokenIs(builder_, TYPE_)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TYPE_);
    result_ = result_ && symbol(builder_, level_ + 1);
    exit_section_(builder_, marker_, TYPE_SYMBOL_EXPORT_ITEM, result_);
    return result_;
  }

  /* ********************************************************** */
  // "type" symbol
  public static boolean type_symbol_import_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_symbol_import_item")) return false;
    if (!nextTokenIs(builder_, TYPE_)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TYPE_);
    result_ = result_ && symbol(builder_, level_ + 1);
    exit_section_(builder_, marker_, TYPE_SYMBOL_IMPORT_ITEM, result_);
    return result_;
  }

  /* ********************************************************** */
  // identifier
  //     | '@' identifier
  //     | '(' identifier type_hint ')'
  //     | '(' '@' identifier type_hint ')'
  static boolean type_var_binding(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = identifier(builder_, level_ + 1);
    if (!result_) result_ = type_var_binding_1(builder_, level_ + 1);
    if (!result_) result_ = type_var_binding_2(builder_, level_ + 1);
    if (!result_) result_ = type_var_binding_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '@' identifier
  private static boolean type_var_binding_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, AT);
    result_ = result_ && identifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' identifier type_hint ')'
  private static boolean type_var_binding_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && identifier(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' '@' identifier type_hint ')'
  private static boolean type_var_binding_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, LEFT_PAREN, AT);
    result_ = result_ && identifier(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // identifier | "(" value_signature")"
  static boolean type_var_binding_plain(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_plain")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = identifier(builder_, level_ + 1);
    if (!result_) result_ = type_var_binding_plain_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "(" value_signature")"
  private static boolean type_var_binding_plain_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_plain_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, LEFT_PAREN);
    result_ = result_ && value_signature(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // identifier binder_atom* guarded_decl
  public static boolean value_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_declaration")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VALUE_DECLARATION, "<value declaration>");
    result_ = identifier(builder_, level_ + 1);
    result_ = result_ && value_declaration_1(builder_, level_ + 1);
    result_ = result_ && guarded_decl(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // binder_atom*
  private static boolean value_declaration_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_declaration_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!binder_atom(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "value_declaration_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // <<set_name value_group_declaration>>
  public static boolean value_declaration_let_binding(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_declaration_let_binding")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _COLLAPSE_, VALUE_DECLARATION_LET_BINDING, "<value declaration let binding>");
    result_ = set_name(builder_, level_ + 1, PurescriptParser::value_group_declaration);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // identifier
  public static boolean value_export_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_export_item")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VALUE_EXPORT_ITEM, "<value export item>");
    result_ = identifier(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // (<<check_name>> (value_signature_declaration | value_declaration))+
  public static boolean value_group_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_group_declaration")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VALUE_GROUP_DECLARATION, "<value group declaration>");
    result_ = value_group_declaration_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!value_group_declaration_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "value_group_declaration", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // <<check_name>> (value_signature_declaration | value_declaration)
  private static boolean value_group_declaration_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_group_declaration_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = check_name(builder_, level_ + 1);
    result_ = result_ && value_group_declaration_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // value_signature_declaration | value_declaration
  private static boolean value_group_declaration_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_group_declaration_0_1")) return false;
    boolean result_;
    result_ = value_signature_declaration(builder_, level_ + 1);
    if (!result_) result_ = value_declaration(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // identifier
  public static boolean value_import_item(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_import_item")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VALUE_IMPORT_ITEM, "<value import item>");
    result_ = identifier(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // identifier type_hint
  public static boolean value_signature(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_signature")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VALUE_SIGNATURE, "<value signature>");
    result_ = identifier(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // value_signature
  public static boolean value_signature_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_signature_declaration")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VALUE_SIGNATURE_DECLARATION, "<value signature declaration>");
    result_ = value_signature(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "where" <<block let_binding >>
  public static boolean where_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "where_body")) return false;
    if (!nextTokenIs(builder_, WHERE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, WHERE_BODY, null);
    result_ = consumeToken(builder_, WHERE);
    pinned_ = result_; // pin = 1
    result_ = result_ && block(builder_, level_ + 1, PurescriptParser::let_binding);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // "_"
  public static boolean wildcard(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "wildcard")) return false;
    if (!nextTokenIs(builder_, UNDERSCORE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, UNDERSCORE);
    exit_section_(builder_, marker_, WILDCARD, result_);
    return result_;
  }

  /* ********************************************************** */
  // Expression root: expression
  // Operator priority table:
  // 0: POSTFIX(type_expression)
  // 1: N_ARY(operator_expression)
  // 2: BINARY(backtick_expression)
  // 3: PREFIX(minus_expression)
  // 4: POSTFIX(call_expression) POSTFIX(at_expression)
  // 5: ATOM(if_expression) ATOM(do_expression) PREFIX(ado_expression) PREFIX(lambda_expression)
  //    ATOM(let_expression) ATOM(case_expression)
  // 6: POSTFIX(record_update_expression)
  // 7: POSTFIX(accessor_expression)
  // 8: ATOM(wildcard_expression) ATOM(hole_expression) ATOM(qualified_identifier_expression) ATOM(qualified_proper_name_expression)
  //    ATOM(symbol_expression) ATOM(boolean_expression) ATOM(char_expression) ATOM(string_expression)
  //    ATOM(number_expression) ATOM(array_expression) ATOM(record_expression) ATOM(parenthesis_expression)
  public static boolean expression(PsiBuilder builder_, int level_, int priority_) {
    if (!recursion_guard_(builder_, level_, "expression")) return false;
    addVariant(builder_, "<expression>");
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, "<expression>");
    result_ = minus_expression(builder_, level_ + 1);
    if (!result_) result_ = if_expression(builder_, level_ + 1);
    if (!result_) result_ = do_expression(builder_, level_ + 1);
    if (!result_) result_ = ado_expression(builder_, level_ + 1);
    if (!result_) result_ = lambda_expression(builder_, level_ + 1);
    if (!result_) result_ = let_expression(builder_, level_ + 1);
    if (!result_) result_ = case_expression(builder_, level_ + 1);
    if (!result_) result_ = wildcard_expression(builder_, level_ + 1);
    if (!result_) result_ = hole_expression(builder_, level_ + 1);
    if (!result_) result_ = qualified_identifier_expression(builder_, level_ + 1);
    if (!result_) result_ = qualified_proper_name_expression(builder_, level_ + 1);
    if (!result_) result_ = symbol_expression(builder_, level_ + 1);
    if (!result_) result_ = boolean_expression(builder_, level_ + 1);
    if (!result_) result_ = char_expression(builder_, level_ + 1);
    if (!result_) result_ = string_expression(builder_, level_ + 1);
    if (!result_) result_ = number_expression(builder_, level_ + 1);
    if (!result_) result_ = array_expression(builder_, level_ + 1);
    if (!result_) result_ = record_expression(builder_, level_ + 1);
    if (!result_) result_ = parenthesis_expression(builder_, level_ + 1);
    pinned_ = result_;
    result_ = result_ && expression_0(builder_, level_ + 1, priority_);
    exit_section_(builder_, level_, marker_, null, result_, pinned_, null);
    return result_ || pinned_;
  }

  public static boolean expression_0(PsiBuilder builder_, int level_, int priority_) {
    if (!recursion_guard_(builder_, level_, "expression_0")) return false;
    boolean result_ = true;
    while (true) {
      Marker marker_ = enter_section_(builder_, level_, _LEFT_, null);
      if (priority_ < 0 && type_hint(builder_, level_ + 1)) {
        result_ = true;
        exit_section_(builder_, level_, marker_, TYPE_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 1 && operator_expression_0(builder_, level_ + 1)) {
        while (true) {
          result_ = report_error_(builder_, expression(builder_, level_, 1));
          if (!operator_expression_0(builder_, level_ + 1)) break;
        }
        exit_section_(builder_, level_, marker_, OPERATOR_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 2 && backtick_operator(builder_, level_ + 1)) {
        result_ = expression(builder_, level_, 2);
        exit_section_(builder_, level_, marker_, BACKTICK_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 4 && call_expression_0(builder_, level_ + 1)) {
        result_ = true;
        exit_section_(builder_, level_, marker_, CALL_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 4 && at_expression_0(builder_, level_ + 1)) {
        result_ = true;
        exit_section_(builder_, level_, marker_, AT_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 6 && record_update_expression_0(builder_, level_ + 1)) {
        result_ = true;
        exit_section_(builder_, level_, marker_, RECORD_UPDATE_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 7 && accessor_expression_0(builder_, level_ + 1)) {
        result_ = true;
        exit_section_(builder_, level_, marker_, ACCESSOR_EXPRESSION, result_, true, null);
      }
      else {
        exit_section_(builder_, level_, marker_, null, false, false, null);
        break;
      }
    }
    return result_;
  }

  // same_line_or_indented qualified_operator
  private static boolean operator_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "operator_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = same_line_or_indented(builder_, level_ + 1);
    result_ = result_ && qualified_operator(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  public static boolean minus_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "minus_expression")) return false;
    if (!nextTokenIsSmart(builder_, MINUS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null);
    result_ = consumeTokenSmart(builder_, MINUS);
    pinned_ = result_;
    result_ = pinned_ && expression(builder_, level_, 3);
    exit_section_(builder_, level_, marker_, MINUS_EXPRESSION, result_, pinned_, null);
    return result_ || pinned_;
  }

  // same_line_or_indented expr5
  private static boolean call_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "call_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = same_line_or_indented(builder_, level_ + 1);
    result_ = result_ && expression(builder_, level_ + 1, 4);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "@"  atom_type
  private static boolean at_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "at_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, AT);
    result_ = result_ && type(builder_, level_ + 1, 5);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // 'if' expression 'then' expression 'else' expression
  public static boolean if_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "if_expression")) return false;
    if (!nextTokenIsSmart(builder_, IF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IF_EXPRESSION, null);
    result_ = consumeTokenSmart(builder_, IF);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, expression(builder_, level_ + 1, -1));
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, THEN)) && result_;
    result_ = pinned_ && report_error_(builder_, expression(builder_, level_ + 1, -1)) && result_;
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, ELSE)) && result_;
    result_ = pinned_ && expression(builder_, level_ + 1, -1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // qualification? "do" do_block
  public static boolean do_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_expression")) return false;
    if (!nextTokenIsSmart(builder_, DO, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DO_EXPRESSION, "<do expression>");
    result_ = do_expression_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DO);
    result_ = result_ && do_block(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // qualification?
  private static boolean do_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_expression_0")) return false;
    qualification(builder_, level_ + 1);
    return true;
  }

  public static boolean ado_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ado_expression")) return false;
    if (!nextTokenIsSmart(builder_, ADO, UPPER)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null);
    result_ = ado_expression_0(builder_, level_ + 1);
    pinned_ = result_;
    result_ = pinned_ && expression(builder_, level_, 5);
    exit_section_(builder_, level_, marker_, ADO_EXPRESSION, result_, pinned_, null);
    return result_ || pinned_;
  }

  // qualification? "ado" do_block 'in'
  private static boolean ado_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ado_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ado_expression_0_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, ADO);
    result_ = result_ && do_block(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, IN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // qualification?
  private static boolean ado_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ado_expression_0_0")) return false;
    qualification(builder_, level_ + 1);
    return true;
  }

  public static boolean lambda_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lambda_expression")) return false;
    if (!nextTokenIsSmart(builder_, BACKSLASH)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null);
    result_ = lambda_expression_0(builder_, level_ + 1);
    pinned_ = result_;
    result_ = pinned_ && expression(builder_, level_, 5);
    exit_section_(builder_, level_, marker_, LAMBDA_EXPRESSION, result_, pinned_, null);
    return result_ || pinned_;
  }

  // '\\' binder_atom+ RIGHT_ARROW
  private static boolean lambda_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lambda_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, BACKSLASH);
    result_ = result_ && lambda_expression_0_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_ARROW);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // binder_atom+
  private static boolean lambda_expression_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lambda_expression_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder_atom(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!binder_atom(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "lambda_expression_0_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // 'let' let_block 'in' expression
  public static boolean let_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_expression")) return false;
    if (!nextTokenIsSmart(builder_, LET)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, LET_EXPRESSION, null);
    result_ = consumeTokenSmart(builder_, LET);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, let_block(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, IN)) && result_;
    result_ = pinned_ && expression(builder_, level_ + 1, -1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // case_head  case_body
  public static boolean case_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_expression")) return false;
    if (!nextTokenIsSmart(builder_, CASE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_EXPRESSION, null);
    result_ = case_head(builder_, level_ + 1);
    pinned_ = result_; // pin = 1
    result_ = result_ && case_body(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // same_line_or_indented record_update
  private static boolean record_update_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = same_line_or_indented(builder_, level_ + 1);
    result_ = result_ && record_update(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("." label)+
  private static boolean accessor_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "accessor_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = accessor_expression_0_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!accessor_expression_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "accessor_expression_0", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "." label
  private static boolean accessor_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "accessor_expression_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, DOT);
    result_ = result_ && label(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '_'
  public static boolean wildcard_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "wildcard_expression")) return false;
    if (!nextTokenIsSmart(builder_, UNDERSCORE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, UNDERSCORE);
    exit_section_(builder_, marker_, WILDCARD_EXPRESSION, result_);
    return result_;
  }

  // identifier "?"
  public static boolean hole_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hole_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, HOLE_EXPRESSION, "<hole expression>");
    result_ = identifier(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, "?");
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // qualification? identifier
  public static boolean qualified_identifier_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_identifier_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUALIFIED_IDENTIFIER_EXPRESSION, "<qualified identifier expression>");
    result_ = qualified_identifier_expression_0(builder_, level_ + 1);
    result_ = result_ && identifier(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // qualification?
  private static boolean qualified_identifier_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_identifier_expression_0")) return false;
    qualification(builder_, level_ + 1);
    return true;
  }

  // qualified_proper_name
  public static boolean qualified_proper_name_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_proper_name_expression")) return false;
    if (!nextTokenIsSmart(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualified_proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, QUALIFIED_PROPER_NAME_EXPRESSION, result_);
    return result_;
  }

  // qualified_symbol
  public static boolean symbol_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, SYMBOL_EXPRESSION, "<symbol expression>");
    result_ = qualified_symbol(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // boolean
  public static boolean boolean_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "boolean_expression")) return false;
    if (!nextTokenIsSmart(builder_, FALSE, TRUE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BOOLEAN_EXPRESSION, "<boolean expression>");
    result_ = boolean_$(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // CHAR
  public static boolean char_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "char_expression")) return false;
    if (!nextTokenIsSmart(builder_, CHAR)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, CHAR);
    exit_section_(builder_, marker_, CHAR_EXPRESSION, result_);
    return result_;
  }

  // string
  public static boolean string_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string_expression")) return false;
    if (!nextTokenIsSmart(builder_, RAW_STRING, STRING)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, STRING_EXPRESSION, "<string expression>");
    result_ = string(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // number
  public static boolean number_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "number_expression")) return false;
    if (!nextTokenIsSmart(builder_, INT, NUMBER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, NUMBER_EXPRESSION, "<number expression>");
    result_ = number(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // '[' (expression ',')* expression?']'
  public static boolean array_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_expression")) return false;
    if (!nextTokenIsSmart(builder_, LEFT_SQUARE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, LEFT_SQUARE);
    result_ = result_ && array_expression_1(builder_, level_ + 1);
    result_ = result_ && array_expression_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_SQUARE);
    exit_section_(builder_, marker_, ARRAY_EXPRESSION, result_);
    return result_;
  }

  // (expression ',')*
  private static boolean array_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!array_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "array_expression_1", pos_)) break;
    }
    return true;
  }

  // expression ','
  private static boolean array_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression(builder_, level_ + 1, -1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expression?
  private static boolean array_expression_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_expression_2")) return false;
    expression(builder_, level_ + 1, -1);
    return true;
  }

  // '{' (record_label ',')* record_label? '}'
  public static boolean record_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_expression")) return false;
    if (!nextTokenIsSmart(builder_, LEFT_BRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, LEFT_BRACE);
    result_ = result_ && record_expression_1(builder_, level_ + 1);
    result_ = result_ && record_expression_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_BRACE);
    exit_section_(builder_, marker_, RECORD_EXPRESSION, result_);
    return result_;
  }

  // (record_label ',')*
  private static boolean record_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!record_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "record_expression_1", pos_)) break;
    }
    return true;
  }

  // record_label ','
  private static boolean record_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_label(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // record_label?
  private static boolean record_expression_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_expression_2")) return false;
    record_label(builder_, level_ + 1);
    return true;
  }

  // '(' <<ignore_offside expression>> ')'
  public static boolean parenthesis_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parenthesis_expression")) return false;
    if (!nextTokenIsSmart(builder_, LEFT_PAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, LEFT_PAREN);
    result_ = result_ && ignore_offside(builder_, level_ + 1, expression_parser_);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, PARENTHESIS_EXPRESSION, result_);
    return result_;
  }

  /* ********************************************************** */
  // Expression root: type
  // Operator priority table:
  // 0: POSTFIX(hinted_type)
  // 1: PREFIX(forall_type)
  // 2: BINARY(function_type) BINARY(constrained_type)
  // 3: N_ARY(operator_type)
  // 4: ATOM(negative_int_type)
  // 5: POSTFIX(app_type)
  // 6: ATOM(wildcard_type) ATOM(variable_type) ATOM(constructor_type) ATOM(symbol_type)
  //    ATOM(string_type) ATOM(int_type) ATOM(hole_type) ATOM(arrow_symbol_type)
  //    ATOM(record_type) ATOM(empty_type) ATOM(row_type) PREFIX(parenthesis_type)
  //    ATOM(kinded_type)
  public static boolean type(PsiBuilder builder_, int level_, int priority_) {
    if (!recursion_guard_(builder_, level_, "type")) return false;
    addVariant(builder_, "<type>");
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, "<type>");
    result_ = forall_type(builder_, level_ + 1);
    if (!result_) result_ = negative_int_type(builder_, level_ + 1);
    if (!result_) result_ = wildcard_type(builder_, level_ + 1);
    if (!result_) result_ = variable_type(builder_, level_ + 1);
    if (!result_) result_ = constructor_type(builder_, level_ + 1);
    if (!result_) result_ = symbol_type(builder_, level_ + 1);
    if (!result_) result_ = string_type(builder_, level_ + 1);
    if (!result_) result_ = int_type(builder_, level_ + 1);
    if (!result_) result_ = hole_type(builder_, level_ + 1);
    if (!result_) result_ = arrow_symbol_type(builder_, level_ + 1);
    if (!result_) result_ = record_type(builder_, level_ + 1);
    if (!result_) result_ = empty_type(builder_, level_ + 1);
    if (!result_) result_ = row_type(builder_, level_ + 1);
    if (!result_) result_ = parenthesis_type(builder_, level_ + 1);
    if (!result_) result_ = kinded_type(builder_, level_ + 1);
    pinned_ = result_;
    result_ = result_ && type_0(builder_, level_ + 1, priority_);
    exit_section_(builder_, level_, marker_, null, result_, pinned_, null);
    return result_ || pinned_;
  }

  public static boolean type_0(PsiBuilder builder_, int level_, int priority_) {
    if (!recursion_guard_(builder_, level_, "type_0")) return false;
    boolean result_ = true;
    while (true) {
      Marker marker_ = enter_section_(builder_, level_, _LEFT_, null);
      if (priority_ < 0 && type_hint(builder_, level_ + 1)) {
        result_ = true;
        exit_section_(builder_, level_, marker_, HINTED_TYPE, result_, true, null);
      }
      else if (priority_ < 2 && consumeTokenSmart(builder_, RIGHT_ARROW)) {
        result_ = type(builder_, level_, 2);
        exit_section_(builder_, level_, marker_, FUNCTION_TYPE, result_, true, null);
      }
      else if (priority_ < 2 && consumeTokenSmart(builder_, RIGHT_FAT_ARROW)) {
        result_ = type(builder_, level_, 2);
        exit_section_(builder_, level_, marker_, CONSTRAINED_TYPE, result_, true, null);
      }
      else if (priority_ < 3 && qualified_operator(builder_, level_ + 1)) {
        while (true) {
          result_ = report_error_(builder_, type(builder_, level_, 3));
          if (!qualified_operator(builder_, level_ + 1)) break;
        }
        exit_section_(builder_, level_, marker_, OPERATOR_TYPE, result_, true, null);
      }
      else if (priority_ < 5 && app_type_0(builder_, level_ + 1)) {
        result_ = true;
        exit_section_(builder_, level_, marker_, APP_TYPE, result_, true, null);
      }
      else {
        exit_section_(builder_, level_, marker_, null, false, false, null);
        break;
      }
    }
    return result_;
  }

  public static boolean forall_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "forall_type")) return false;
    if (!nextTokenIsSmart(builder_, FORALL, FORALLU)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null);
    result_ = forall_type_0(builder_, level_ + 1);
    pinned_ = result_;
    result_ = pinned_ && type(builder_, level_, 1);
    exit_section_(builder_, level_, marker_, FORALL_TYPE, result_, pinned_, null);
    return result_ || pinned_;
  }

  // forall type_var_binding+ "."
  private static boolean forall_type_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "forall_type_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = forall(builder_, level_ + 1);
    result_ = result_ && forall_type_0_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, DOT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // type_var_binding+
  private static boolean forall_type_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "forall_type_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_var_binding(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!type_var_binding(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "forall_type_0_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '-' INT
  public static boolean negative_int_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "negative_int_type")) return false;
    if (!nextTokenIsSmart(builder_, MINUS)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokensSmart(builder_, 0, MINUS, INT);
    exit_section_(builder_, marker_, NEGATIVE_INT_TYPE, result_);
    return result_;
  }

  // same_line_or_indented atom_type
  private static boolean app_type_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "app_type_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = same_line_or_indented(builder_, level_ + 1);
    result_ = result_ && type(builder_, level_ + 1, 5);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "_"
  public static boolean wildcard_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "wildcard_type")) return false;
    if (!nextTokenIsSmart(builder_, UNDERSCORE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, UNDERSCORE);
    exit_section_(builder_, marker_, WILDCARD_TYPE, result_);
    return result_;
  }

  // identifier
  public static boolean variable_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "variable_type")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VARIABLE_TYPE, "<variable type>");
    result_ = identifier(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // qualified_proper_name
  public static boolean constructor_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "constructor_type")) return false;
    if (!nextTokenIsSmart(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualified_proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, CONSTRUCTOR_TYPE, result_);
    return result_;
  }

  // qualified_symbol
  public static boolean symbol_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol_type")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, SYMBOL_TYPE, "<symbol type>");
    result_ = qualified_symbol(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // string
  public static boolean string_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string_type")) return false;
    if (!nextTokenIsSmart(builder_, RAW_STRING, STRING)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, STRING_TYPE, "<string type>");
    result_ = string(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // INT
  public static boolean int_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "int_type")) return false;
    if (!nextTokenIsSmart(builder_, INT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, INT);
    exit_section_(builder_, marker_, INT_TYPE, result_);
    return result_;
  }

  // identifier "?"
  public static boolean hole_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hole_type")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, HOLE_TYPE, "<hole type>");
    result_ = identifier(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, "?");
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // SYMBOL_ARR
  public static boolean arrow_symbol_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "arrow_symbol_type")) return false;
    if (!nextTokenIsSmart(builder_, SYMBOL_ARR)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, SYMBOL_ARR);
    exit_section_(builder_, marker_, ARROW_SYMBOL_TYPE, result_);
    return result_;
  }

  // "{" row "}"
  public static boolean record_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_type")) return false;
    if (!nextTokenIsSmart(builder_, LEFT_BRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, LEFT_BRACE);
    result_ = result_ && row(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_BRACE);
    exit_section_(builder_, marker_, RECORD_TYPE, result_);
    return result_;
  }

  // "(" ")"
  public static boolean empty_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "empty_type")) return false;
    if (!nextTokenIsSmart(builder_, LEFT_PAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokensSmart(builder_, 0, LEFT_PAREN, RIGHT_PAREN);
    exit_section_(builder_, marker_, EMPTY_TYPE, result_);
    return result_;
  }

  // "(" row ")"
  public static boolean row_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row_type")) return false;
    if (!nextTokenIsSmart(builder_, LEFT_PAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, LEFT_PAREN);
    result_ = result_ && row(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, ROW_TYPE, result_);
    return result_;
  }

  public static boolean parenthesis_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parenthesis_type")) return false;
    if (!nextTokenIsSmart(builder_, LEFT_PAREN)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null);
    result_ = consumeTokenSmart(builder_, LEFT_PAREN);
    pinned_ = result_;
    result_ = pinned_ && type(builder_, level_, -1);
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, RIGHT_PAREN)) && result_;
    exit_section_(builder_, level_, marker_, PARENTHESIS_TYPE, result_, pinned_, null);
    return result_ || pinned_;
  }

  // "(" type_kinded_atom type_hint")"
  public static boolean kinded_type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "kinded_type")) return false;
    if (!nextTokenIsSmart(builder_, LEFT_PAREN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, LEFT_PAREN);
    result_ = result_ && type_kinded_atom(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, RIGHT_PAREN);
    exit_section_(builder_, marker_, KINDED_TYPE, result_);
    return result_;
  }

  static final Parser expression_parser_ = (builder_, level_) -> expression(builder_, level_ + 1, -1);
}
