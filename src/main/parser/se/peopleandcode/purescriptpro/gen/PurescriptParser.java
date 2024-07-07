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
    create_token_set_(ADO_EXPRESSION, ARRAY_EXPRESSION, AT_EXPRESSION, BACKTICK_EXPRESSION,
      BOOLEAN_EXPRESSION, CALL_EXPRESSION, CASE_EXPRESSION, CHAR_EXPRESSION,
      DO_EXPRESSION, EXPRESSION, HOLE_EXPRESSION, IF_EXPRESSION,
      LAMBDA_EXPRESSION, LET_EXPRESSION, MINUS_EXPRESSION, NUMBER_EXPRESSION,
      OPERATOR_EXPRESSION, PARENTHESIS_EXPRESSION, QUALIFIED_IDENTIFIER_EXPRESSION, QUALIFIED_PROPER_NAME_EXPRESSION,
      RECORD_EXPRESSION, RECORD_UPDATE_EXPRESSION, STRING_EXPRESSION, SYMBOL_EXPRESSION,
      TYPE_EXPRESSION, WILDCARD_EXPRESSION),
  };

  /* ********************************************************** */
  // atom_expression ("." label)*
  static boolean accessor_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "accessor_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expression(builder_, level_ + 1, 5);
    result_ = result_ && accessor_expression_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("." label)*
  private static boolean accessor_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "accessor_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!accessor_expression_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "accessor_expression_1", pos_)) break;
    }
    return true;
  }

  // "." label
  private static boolean accessor_expression_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "accessor_expression_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_DOT);
    result_ = result_ && label(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "ado" do_statements
  static boolean ado_block(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ado_block")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_ADO)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, TOKEN_LOWER_ADO);
    pinned_ = result_; // pin = 1
    result_ = result_ && do_statements(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // "[" possibly_typed_binder ("," possibly_typed_binder)*  "]"
  public static boolean array_binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_binder")) return false;
    if (!nextTokenIs(builder_, TOKEN_LEFT_SQUARE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_SQUARE);
    result_ = result_ && possibly_typed_binder(builder_, level_ + 1);
    result_ = result_ && array_binder_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_SQUARE);
    exit_section_(builder_, marker_, ARRAY_BINDER, result_);
    return result_;
  }

  // ("," possibly_typed_binder)*
  private static boolean array_binder_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_binder_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!array_binder_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "array_binder_2", pos_)) break;
    }
    return true;
  }

  // "," possibly_typed_binder
  private static boolean array_binder_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_binder_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && possibly_typed_binder(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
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
    result_ = consumeToken(builder_, TOKEN_OPERATOR_MINUS);
    result_ = result_ && number(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // wildcard
  //      |   identifier ["@" binder_atom]
  //      |   qualified_proper_name
  //      |   boolean
  //      |   char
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
    if (!result_) result_ = char_$(builder_, level_ + 1);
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
    result_ = consumeToken(builder_, TOKEN_OPERATOR_AT);
    result_ = result_ && binder_atom(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "(" possibly_typed_binder ")"
  private static boolean binder_atom_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_9")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && possibly_typed_binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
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
  // possibly_typed_binder "<-" expression
  public static boolean binder_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_statement")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BINDER_STATEMENT, "<binder statement>");
    result_ = possibly_typed_binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LEFT_ARROW);
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "," binder
  static boolean binder_tail(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_tail")) return false;
    if (!nextTokenIs(builder_, TOKEN_COMMA)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    pinned_ = result_; // pin = 1
    result_ = result_ && binder(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // <<lexem ("true" | "false")>>
  public static boolean boolean_$(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "boolean_$")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BOOLEAN, "<boolean $>");
    result_ = lexem(builder_, level_ + 1, PurescriptParser::boolean_0_0);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // "true" | "false"
  private static boolean boolean_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "boolean_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, TOKEN_LOWER_TRUE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_FALSE);
    return result_;
  }

  /* ********************************************************** */
  // 'of' <<block case_branch+>>
  public static boolean case_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_body")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_OF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_BODY, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_OF);
    pinned_ = result_; // pin = 1
    result_ = result_ && block(builder_, level_ + 1, PurescriptParser::case_body_1_0);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // case_branch+
  private static boolean case_body_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_body_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = case_branch(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!case_branch(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "case_body_1_0", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // indent binder (binder_tail)* (case_branch_body | (guard case_branch_body)+)
  public static boolean case_branch(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_BRANCH, "<case branch>");
    result_ = indent(builder_, level_ + 1);
    result_ = result_ && binder(builder_, level_ + 1);
    result_ = result_ && case_branch_2(builder_, level_ + 1);
    result_ = result_ && case_branch_3(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (binder_tail)*
  private static boolean case_branch_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!case_branch_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "case_branch_2", pos_)) break;
    }
    return true;
  }

  // (binder_tail)
  private static boolean case_branch_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder_tail(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // case_branch_body | (guard case_branch_body)+
  private static boolean case_branch_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = case_branch_body(builder_, level_ + 1);
    if (!result_) result_ = case_branch_3_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (guard case_branch_body)+
  private static boolean case_branch_3_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_3_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = case_branch_3_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!case_branch_3_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "case_branch_3_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // guard case_branch_body
  private static boolean case_branch_3_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_3_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = guard(builder_, level_ + 1);
    result_ = result_ && case_branch_body(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "->" expr_where
  public static boolean case_branch_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_body")) return false;
    if (!nextTokenIs(builder_, TOKEN_RIGHT_ARROW)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_BRANCH_BODY, null);
    result_ = consumeToken(builder_, TOKEN_RIGHT_ARROW);
    pinned_ = result_; // pin = 1
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // 'case' expression (expression_tail)*
  public static boolean case_head(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_head")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_CASE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_HEAD, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_CASE);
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
  // <<lexem LIT_CHAR>>
  public static boolean char_$(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "char_$")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CHAR, "<char $>");
    result_ = lexem(builder_, level_ + 1, LIT_CHAR_parser_);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "class" (constrints "<=")* class_name_and_fun_deps ["where" class_member+]
  public static boolean class_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_CLASS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CLASS_DECLARATION, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_CLASS);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, class_declaration_1(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, class_name_and_fun_deps(builder_, level_ + 1)) && result_;
    result_ = pinned_ && class_declaration_3(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // (constrints "<=")*
  private static boolean class_declaration_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!class_declaration_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "class_declaration_1", pos_)) break;
    }
    return true;
  }

  // constrints "<="
  private static boolean class_declaration_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, CONSTRINTS);
    result_ = result_ && consumeToken(builder_, "<=");
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["where" class_member+]
  private static boolean class_declaration_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration_3")) return false;
    class_declaration_3_0(builder_, level_ + 1);
    return true;
  }

  // "where" class_member+
  private static boolean class_declaration_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_WHERE);
    result_ = result_ && class_declaration_3_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // class_member+
  private static boolean class_declaration_3_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_declaration_3_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = class_member(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!class_member(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "class_declaration_3_0_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // value_signature
  static boolean class_member(PsiBuilder builder_, int level_) {
    return value_signature(builder_, level_ + 1);
  }

  /* ********************************************************** */
  // proper_name type_var_binding_plain ["|" fundep ( "," fundep)*]
  static boolean class_name_and_fun_deps(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "class_name_and_fun_deps")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && type_var_binding_plain(builder_, level_ + 1);
    result_ = result_ && class_name_and_fun_deps_2(builder_, level_ + 1);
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
    result_ = consumeToken(builder_, TOKEN_PIPE);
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
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && fundep(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // proper_name type_atom*
  static boolean data_ctor(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_ctor")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && data_ctor_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // type_atom*
  private static boolean data_ctor_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_ctor_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_atom(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "data_ctor_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // 'data' proper_name type_var_binding_plain* ["=" data_ctor ("|" data_ctor )*]
  public static boolean data_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_declaration")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_DATA)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DATA_DECLARATION, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_DATA);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, proper_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, data_declaration_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && data_declaration_3(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // type_var_binding_plain*
  private static boolean data_declaration_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_declaration_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_var_binding_plain(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "data_declaration_2", pos_)) break;
    }
    return true;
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
    result_ = consumeToken(builder_, TOKEN_EQUALS);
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
    result_ = consumeToken(builder_, TOKEN_PIPE);
    result_ = result_ && data_ctor(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "(..)"
  //     | "(" ")"
  //     | "(" proper_name ("," proper_name )* ")"
  public static boolean data_members(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_members")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DATA_MEMBERS, "<data members>");
    result_ = consumeToken(builder_, "(..)");
    if (!result_) result_ = parseTokens(builder_, 0, TOKEN_LEFT_PAREN, TOKEN_RIGHT_PAREN);
    if (!result_) result_ = data_members_2(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // "(" proper_name ("," proper_name )* ")"
  private static boolean data_members_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_members_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && data_members_2_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," proper_name )*
  private static boolean data_members_2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_members_2_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!data_members_2_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "data_members_2_2", pos_)) break;
    }
    return true;
  }

  // "," proper_name
  private static boolean data_members_2_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "data_members_2_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // data_declaration
  //     | type_declaration
  //     | class_declaration
  //     | instance_declaration
  //     | newtype_declaration
  //     | "data" proper_name type_hint
  //     | "newtype" proper_name type_hint
  //     | "type" proper_name type_hint
  //     | derive_declaration
  //     | derive_new_type_declaration
  //     | value_signature_declaration
  //     | value_declaration
  //     | fixity
  //     | foreign_import_declaration
  //     | foreign_import_data_declaration
  //     | "type" "role" proper_name role+
  static boolean decl(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = data_declaration(builder_, level_ + 1);
    if (!result_) result_ = type_declaration(builder_, level_ + 1);
    if (!result_) result_ = class_declaration(builder_, level_ + 1);
    if (!result_) result_ = instance_declaration(builder_, level_ + 1);
    if (!result_) result_ = newtype_declaration(builder_, level_ + 1);
    if (!result_) result_ = decl_5(builder_, level_ + 1);
    if (!result_) result_ = decl_6(builder_, level_ + 1);
    if (!result_) result_ = decl_7(builder_, level_ + 1);
    if (!result_) result_ = derive_declaration(builder_, level_ + 1);
    if (!result_) result_ = derive_new_type_declaration(builder_, level_ + 1);
    if (!result_) result_ = value_signature_declaration(builder_, level_ + 1);
    if (!result_) result_ = value_declaration(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, FIXITY);
    if (!result_) result_ = foreign_import_declaration(builder_, level_ + 1);
    if (!result_) result_ = foreign_import_data_declaration(builder_, level_ + 1);
    if (!result_) result_ = decl_15(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "data" proper_name type_hint
  private static boolean decl_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_DATA);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "newtype" proper_name type_hint
  private static boolean decl_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_NEWTYPE);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "type" proper_name type_hint
  private static boolean decl_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_TYPE);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "type" "role" proper_name role+
  private static boolean decl_15(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_15")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_LOWER_TYPE, TOKEN_LOWER_ROLE);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && decl_15_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // role+
  private static boolean decl_15_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_15_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = role(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!role(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "decl_15_3", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [decl ["else"] (END decl ["else"])*]
  public static boolean declarations(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DECLARATIONS, "<declarations>");
    declarations_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  // decl ["else"] (END decl ["else"])*
  private static boolean declarations_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = decl(builder_, level_ + 1);
    result_ = result_ && declarations_0_1(builder_, level_ + 1);
    result_ = result_ && declarations_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["else"]
  private static boolean declarations_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations_0_1")) return false;
    consumeToken(builder_, TOKEN_LOWER_ELSE);
    return true;
  }

  // (END decl ["else"])*
  private static boolean declarations_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!declarations_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "declarations_0_2", pos_)) break;
    }
    return true;
  }

  // END decl ["else"]
  private static boolean declarations_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, END);
    result_ = result_ && decl(builder_, level_ + 1);
    result_ = result_ && declarations_0_2_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["else"]
  private static boolean declarations_0_2_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "declarations_0_2_0_2")) return false;
    consumeToken(builder_, TOKEN_LOWER_ELSE);
    return true;
  }

  /* ********************************************************** */
  // "module" module_name [exports] "where" END? imports END? declarations END?
  public static boolean depurescript_file(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "depurescript_file")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_MODULE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_MODULE);
    result_ = result_ && module_name(builder_, level_ + 1);
    result_ = result_ && depurescript_file_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_WHERE);
    result_ = result_ && depurescript_file_4(builder_, level_ + 1);
    result_ = result_ && imports(builder_, level_ + 1);
    result_ = result_ && depurescript_file_6(builder_, level_ + 1);
    result_ = result_ && declarations(builder_, level_ + 1);
    result_ = result_ && depurescript_file_8(builder_, level_ + 1);
    exit_section_(builder_, marker_, DEPURESCRIPT_FILE, result_);
    return result_;
  }

  // [exports]
  private static boolean depurescript_file_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "depurescript_file_2")) return false;
    exports(builder_, level_ + 1);
    return true;
  }

  // END?
  private static boolean depurescript_file_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "depurescript_file_4")) return false;
    consumeToken(builder_, END);
    return true;
  }

  // END?
  private static boolean depurescript_file_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "depurescript_file_6")) return false;
    consumeToken(builder_, END);
    return true;
  }

  // END?
  private static boolean depurescript_file_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "depurescript_file_8")) return false;
    consumeToken(builder_, END);
    return true;
  }

  /* ********************************************************** */
  // "derive" instance_head
  public static boolean derive_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "derive_declaration")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_DERIVE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_DERIVE);
    result_ = result_ && instance_head(builder_, level_ + 1);
    exit_section_(builder_, marker_, DERIVE_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // "derive" "newtype" instance_head
  public static boolean derive_new_type_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "derive_new_type_declaration")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_DERIVE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_LOWER_DERIVE, TOKEN_LOWER_NEWTYPE);
    result_ = result_ && instance_head(builder_, level_ + 1);
    exit_section_(builder_, marker_, DERIVE_NEW_TYPE_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // "do" <<block do_statements >>
  public static boolean do_block(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_block")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_DO)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DO_BLOCK, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_DO);
    pinned_ = result_; // pin = 1
    result_ = result_ && block(builder_, level_ + 1, PurescriptParser::do_statements);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // let_statement | binder_statement | expression
  public static boolean do_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_statement")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DO_STATEMENT, "<do statement>");
    result_ = let_statement(builder_, level_ + 1);
    if (!result_) result_ = binder_statement(builder_, level_ + 1);
    if (!result_) result_ = expression(builder_, level_ + 1, -1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // do_statement | (indent do_statement)+
  public static boolean do_statements(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_statements")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, DO_STATEMENTS, "<do statements>");
    result_ = do_statement(builder_, level_ + 1);
    if (!result_) result_ = do_statements_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (indent do_statement)+
  private static boolean do_statements_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_statements_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = do_statements_1_0(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!do_statements_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "do_statements_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // indent do_statement
  private static boolean do_statements_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_statements_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = indent(builder_, level_ + 1);
    result_ = result_ && do_statement(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // <<lexem (identifier
  //   | symbol
  //   | proper_name [data_members]
  //   | "type" symbol
  //   | "class" proper_name
  //   | "module" module_name
  //   )>>
  public static boolean export(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, EXPORT, "<export>");
    result_ = lexem(builder_, level_ + 1, PurescriptParser::export_0_0);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // identifier
  //   | symbol
  //   | proper_name [data_members]
  //   | "type" symbol
  //   | "class" proper_name
  //   | "module" module_name
  private static boolean export_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = identifier(builder_, level_ + 1);
    if (!result_) result_ = symbol(builder_, level_ + 1);
    if (!result_) result_ = export_0_0_2(builder_, level_ + 1);
    if (!result_) result_ = export_0_0_3(builder_, level_ + 1);
    if (!result_) result_ = export_0_0_4(builder_, level_ + 1);
    if (!result_) result_ = export_0_0_5(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // proper_name [data_members]
  private static boolean export_0_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_0_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && export_0_0_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [data_members]
  private static boolean export_0_0_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_0_0_2_1")) return false;
    data_members(builder_, level_ + 1);
    return true;
  }

  // "type" symbol
  private static boolean export_0_0_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_0_0_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_TYPE);
    result_ = result_ && symbol(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "class" proper_name
  private static boolean export_0_0_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_0_0_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_CLASS);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "module" module_name
  private static boolean export_0_0_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_0_0_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_MODULE);
    result_ = result_ && module_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // <<lexem "(">> export (<<lexem ",">> export)*<<lexem ")">>
  public static boolean exports(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, EXPORTS, "<exports>");
    result_ = lexem(builder_, level_ + 1, TOKEN_LEFT_PAREN_parser_);
    result_ = result_ && export(builder_, level_ + 1);
    result_ = result_ && exports_2(builder_, level_ + 1);
    result_ = result_ && lexem(builder_, level_ + 1, TOKEN_RIGHT_PAREN_parser_);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (<<lexem ",">> export)*
  private static boolean exports_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!exports_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "exports_2", pos_)) break;
    }
    return true;
  }

  // <<lexem ",">> export
  private static boolean exports_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = lexem(builder_, level_ + 1, TOKEN_COMMA_parser_);
    result_ = result_ && export(builder_, level_ + 1);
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
  // ',' expression
  static boolean expression_tail(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expression_tail")) return false;
    if (!nextTokenIs(builder_, TOKEN_COMMA)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    pinned_ = result_; // pin = 1
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // "forall" | "∀"
  static boolean forall(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "forall")) return false;
    if (!nextTokenIs(builder_, "", TOKEN_FORALL, TOKEN_FORALLU)) return false;
    boolean result_;
    result_ = consumeToken(builder_, TOKEN_FORALL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_FORALLU);
    return result_;
  }

  /* ********************************************************** */
  // "foreign" "import" "data" proper_name type_hint
  public static boolean foreign_import_data_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "foreign_import_data_declaration")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_FOREIGN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_LOWER_FOREIGN, TOKEN_LOWER_IMPORT, TOKEN_LOWER_DATA);
    result_ = result_ && proper_name(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, FOREIGN_IMPORT_DATA_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // "foreign" "import" value_signature
  public static boolean foreign_import_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "foreign_import_declaration")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_FOREIGN)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_LOWER_FOREIGN, TOKEN_LOWER_IMPORT);
    result_ = result_ && value_signature(builder_, level_ + 1);
    exit_section_(builder_, marker_, FOREIGN_IMPORT_DECLARATION, result_);
    return result_;
  }

  /* ********************************************************** */
  // identifier* "->" identifier+
  static boolean fundep(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fundep")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = fundep_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_ARROW);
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

  // identifier+
  private static boolean fundep_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fundep_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = identifier(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!identifier(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "fundep_2", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "|" operator_expression ("," operator_expression)*
  public static boolean guard(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guard")) return false;
    if (!nextTokenIs(builder_, TOKEN_PIPE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, GUARD, null);
    result_ = consumeToken(builder_, TOKEN_PIPE);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, expression(builder_, level_ + 1, 0));
    result_ = pinned_ && guard_2(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // ("," operator_expression)*
  private static boolean guard_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guard_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!guard_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "guard_2", pos_)) break;
    }
    return true;
  }

  // "," operator_expression
  private static boolean guard_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guard_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && expression(builder_, level_ + 1, 0);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // no_guard | guarded_decl_expr+
  static boolean guarded_decl(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_decl")) return false;
    if (!nextTokenIs(builder_, "", TOKEN_EQUALS, TOKEN_PIPE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = no_guard(builder_, level_ + 1);
    if (!result_) result_ = guarded_decl_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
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
  static boolean guarded_decl_expr(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_decl_expr")) return false;
    if (!nextTokenIs(builder_, TOKEN_PIPE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = guard(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_EQUALS);
    pinned_ = result_; // pin = 2
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // <<lexem (LOWER | "as" | "hiding" | "role" | "nominal" | "representational" | "phantom")>>
  public static boolean identifier(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "identifier")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IDENTIFIER, "<identifier>");
    result_ = lexem(builder_, level_ + 1, PurescriptParser::identifier_0_0);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // LOWER | "as" | "hiding" | "role" | "nominal" | "representational" | "phantom"
  private static boolean identifier_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "identifier_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LOWER);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_AS);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_HIDING);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_ROLE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_NOMINAL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_REPRESENTATIONAL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_PHANTOM);
    return result_;
  }

  /* ********************************************************** */
  // identifier
  //      | symbol
  //      | proper_name [data_members]
  //      | "type" symbol
  //      | "class" proper_name
  public static boolean import_$(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_$")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IMPORT, "<import $>");
    result_ = identifier(builder_, level_ + 1);
    if (!result_) result_ = symbol(builder_, level_ + 1);
    if (!result_) result_ = import_2(builder_, level_ + 1);
    if (!result_) result_ = import_3(builder_, level_ + 1);
    if (!result_) result_ = import_4(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // proper_name [data_members]
  private static boolean import_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && import_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [data_members]
  private static boolean import_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_2_1")) return false;
    data_members(builder_, level_ + 1);
    return true;
  }

  // "type" symbol
  private static boolean import_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_TYPE);
    result_ = result_ && symbol(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "class" proper_name
  private static boolean import_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_CLASS);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "import" module_name ["hiding"] ("(" import ("," import)* ")")* ("as" module_name)?
  public static boolean import_decl(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_IMPORT)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_IMPORT);
    result_ = result_ && module_name(builder_, level_ + 1);
    result_ = result_ && import_decl_2(builder_, level_ + 1);
    result_ = result_ && import_decl_3(builder_, level_ + 1);
    result_ = result_ && import_decl_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, IMPORT_DECL, result_);
    return result_;
  }

  // ["hiding"]
  private static boolean import_decl_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_2")) return false;
    consumeToken(builder_, TOKEN_LOWER_HIDING);
    return true;
  }

  // ("(" import ("," import)* ")")*
  private static boolean import_decl_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_3")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!import_decl_3_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "import_decl_3", pos_)) break;
    }
    return true;
  }

  // "(" import ("," import)* ")"
  private static boolean import_decl_3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_3_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && import_$(builder_, level_ + 1);
    result_ = result_ && import_decl_3_0_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," import)*
  private static boolean import_decl_3_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_3_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!import_decl_3_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "import_decl_3_0_2", pos_)) break;
    }
    return true;
  }

  // "," import
  private static boolean import_decl_3_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_3_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && import_$(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("as" module_name)?
  private static boolean import_decl_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_4")) return false;
    import_decl_4_0(builder_, level_ + 1);
    return true;
  }

  // "as" module_name
  private static boolean import_decl_4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_decl_4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_AS);
    result_ = result_ && module_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // [import_decl (END import_decl)*]
  public static boolean imports(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "imports")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IMPORTS, "<imports>");
    imports_0(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  // import_decl (END import_decl)*
  private static boolean imports_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "imports_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = import_decl(builder_, level_ + 1);
    result_ = result_ && imports_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (END import_decl)*
  private static boolean imports_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "imports_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!imports_0_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "imports_0_1", pos_)) break;
    }
    return true;
  }

  // END import_decl
  private static boolean imports_0_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "imports_0_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, END);
    result_ = result_ && import_decl(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // <<equal_indent END>>
  static boolean indent(PsiBuilder builder_, int level_) {
    return equal_indent(builder_, level_ + 1, END_parser_);
  }

  /* ********************************************************** */
  // type_atom*
  public static boolean instance_arguments(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_arguments")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_ARGUMENTS, "<instance arguments>");
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type_atom(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "instance_arguments", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  /* ********************************************************** */
  // value_signature | value_declaration
  static boolean instance_binding(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_binding")) return false;
    boolean result_;
    result_ = value_signature(builder_, level_ + 1);
    if (!result_) result_ = value_declaration(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // "where" instance_binding+
  public static boolean instance_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_body")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_WHERE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_BODY, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_WHERE);
    pinned_ = result_; // pin = 1
    result_ = result_ && instance_body_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // instance_binding+
  private static boolean instance_body_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_body_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = instance_binding(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!instance_binding(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "instance_body_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // instance_head [instance_body]
  public static boolean instance_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_declaration")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_INSTANCE)) return false;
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
  // "instance" [identifier "::"] [constraints "=>"] instance_name instance_arguments
  public static boolean instance_head(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_INSTANCE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_HEAD, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_INSTANCE);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, instance_head_1(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, instance_head_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, instance_name(builder_, level_ + 1)) && result_;
    result_ = pinned_ && instance_arguments(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // [identifier "::"]
  private static boolean instance_head_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head_1")) return false;
    instance_head_1_0(builder_, level_ + 1);
    return true;
  }

  // identifier "::"
  private static boolean instance_head_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = identifier(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_DOUBLE_COLON);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [constraints "=>"]
  private static boolean instance_head_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head_2")) return false;
    parseTokens(builder_, 0, CONSTRAINTS, TOKEN_RIGHT_FAT_ARROW);
    return true;
  }

  /* ********************************************************** */
  // qualified_proper_name
  public static boolean instance_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_name")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_NAME, "<instance name>");
    result_ = qualified_proper_name(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // <<lexem LIT_INT>>
  public static boolean int_$(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "int_$")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INT, "<int $>");
    result_ = lexem(builder_, level_ + 1, LIT_INT_parser_);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // <<lexem (LOWER
  //     | LIT_STRING
  //     | LIT_RAW_STRING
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
  //     | 'where')>>
  static boolean label(PsiBuilder builder_, int level_) {
    return lexem(builder_, level_ + 1, PurescriptParser::label_0_0);
  }

  // LOWER
  //     | LIT_STRING
  //     | LIT_RAW_STRING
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
  private static boolean label_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "label_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LOWER);
    if (!result_) result_ = consumeToken(builder_, LIT_STRING);
    if (!result_) result_ = consumeToken(builder_, LIT_RAW_STRING);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_ADO);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_AS);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_CASE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_CLASS);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_DATA);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_DERIVE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_DO);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_ELSE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_FALSE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_FORALL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_FOREIGN);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_HIDING);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_IMPORT);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_IF);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_IN);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_INFIX);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_INFIXL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_INFIXR);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_INSTANCE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_LET);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_MODULE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_NEWTYPE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_NOMINAL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_OF);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_PHANTOM);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_REPRESENTATIONAL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_ROLE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_THEN);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_TRUE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_TYPE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_WHERE);
    return result_;
  }

  /* ********************************************************** */
  // value_signature | value_declaration | naked_binder
  static boolean let_binding(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_binding")) return false;
    boolean result_;
    result_ = value_signature(builder_, level_ + 1);
    if (!result_) result_ = value_declaration(builder_, level_ + 1);
    if (!result_) result_ = naked_binder(builder_, level_ + 1);
    return result_;
  }

  /* ********************************************************** */
  // "let" let_binding*
  public static boolean let_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_statement")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_LET)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, LET_STATEMENT, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_LET);
    pinned_ = result_; // pin = 1
    result_ = result_ && let_statement_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // let_binding*
  private static boolean let_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_statement_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!let_binding(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "let_statement_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // <<larger_indent END>> <<p>>
  static boolean lexem(PsiBuilder builder_, int level_, Parser p) {
    if (!recursion_guard_(builder_, level_, "lexem")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = larger_indent(builder_, level_ + 1, END_parser_);
    result_ = result_ && p.parse(builder_, level_);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // <<lexem UPPER>> (<<lexem".">> <<lexem UPPER>>)*
  public static boolean module_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_name")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MODULE_NAME, "<module name>");
    result_ = lexem(builder_, level_ + 1, UPPER_parser_);
    result_ = result_ && module_name_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (<<lexem".">> <<lexem UPPER>>)*
  private static boolean module_name_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_name_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!module_name_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "module_name_1", pos_)) break;
    }
    return true;
  }

  // <<lexem".">> <<lexem UPPER>>
  private static boolean module_name_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_name_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = lexem(builder_, level_ + 1, TOKEN_DOT_parser_);
    result_ = result_ && lexem(builder_, level_ + 1, UPPER_parser_);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // binder '=' expr_where
  static boolean naked_binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "naked_binder")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_EQUALS);
    pinned_ = result_; // pin = 2
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // "=" proper_name type_atom
  static boolean newtype_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "newtype_body")) return false;
    if (!nextTokenIs(builder_, TOKEN_EQUALS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, TOKEN_EQUALS);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, proper_name(builder_, level_ + 1));
    result_ = pinned_ && type_atom(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // "newtype" proper_name type_var_binding_plain* newtype_body
  public static boolean newtype_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "newtype_declaration")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_NEWTYPE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, NEWTYPE_DECLARATION, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_NEWTYPE);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, proper_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, newtype_declaration_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && newtype_body(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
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
  // '=' expr_where
  static boolean no_guard(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "no_guard")) return false;
    if (!nextTokenIs(builder_, TOKEN_EQUALS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, TOKEN_EQUALS);
    pinned_ = result_; // pin = 1
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // <<lexem (LIT_INT | LIT_NUMBER)>>
  public static boolean number(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "number")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, NUMBER, "<number>");
    result_ = lexem(builder_, level_ + 1, PurescriptParser::number_0_0);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // LIT_INT | LIT_NUMBER
  private static boolean number_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "number_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LIT_INT);
    if (!result_) result_ = consumeToken(builder_, LIT_NUMBER);
    return result_;
  }

  /* ********************************************************** */
  // <<lexem (OPERATOR | '<=' | '-' | ':')>>
  public static boolean op(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "op")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, OP, "<op>");
    result_ = lexem(builder_, level_ + 1, PurescriptParser::op_0_0);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // OPERATOR | '<=' | '-' | ':'
  private static boolean op_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "op_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, OPERATOR);
    if (!result_) result_ = consumeToken(builder_, "<=");
    if (!result_) result_ = consumeToken(builder_, TOKEN_OPERATOR_MINUS);
    if (!result_) result_ = consumeToken(builder_, TOKEN_COLON);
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
  // <<lexem UPPER>>
  public static boolean proper_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "proper_name")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, PROPER_NAME, "<proper name>");
    result_ = lexem(builder_, level_ + 1, UPPER_parser_);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // "module" module_name [exports] "where" END? imports END? declarations END?
  static boolean purescript_file(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "purescript_file")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_MODULE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_MODULE);
    result_ = result_ && module_name(builder_, level_ + 1);
    result_ = result_ && purescript_file_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_WHERE);
    result_ = result_ && purescript_file_4(builder_, level_ + 1);
    result_ = result_ && imports(builder_, level_ + 1);
    result_ = result_ && purescript_file_6(builder_, level_ + 1);
    result_ = result_ && declarations(builder_, level_ + 1);
    result_ = result_ && purescript_file_8(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [exports]
  private static boolean purescript_file_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "purescript_file_2")) return false;
    exports(builder_, level_ + 1);
    return true;
  }

  // END?
  private static boolean purescript_file_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "purescript_file_4")) return false;
    consumeToken(builder_, END);
    return true;
  }

  // END?
  private static boolean purescript_file_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "purescript_file_6")) return false;
    consumeToken(builder_, END);
    return true;
  }

  // END?
  private static boolean purescript_file_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "purescript_file_8")) return false;
    consumeToken(builder_, END);
    return true;
  }

  /* ********************************************************** */
  // (qualifier )* op
  public static boolean qualified_operator(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_operator")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUALIFIED_OPERATOR, "<qualified operator>");
    result_ = qualified_operator_0(builder_, level_ + 1);
    result_ = result_ && op(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (qualifier )*
  private static boolean qualified_operator_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_operator_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!qualified_operator_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qualified_operator_0", pos_)) break;
    }
    return true;
  }

  // (qualifier )
  private static boolean qualified_operator_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_operator_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (qualifier)* proper_name
  public static boolean qualified_proper_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_proper_name")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUALIFIED_PROPER_NAME, "<qualified proper name>");
    result_ = qualified_proper_name_0(builder_, level_ + 1);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (qualifier)*
  private static boolean qualified_proper_name_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_proper_name_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!qualified_proper_name_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qualified_proper_name_0", pos_)) break;
    }
    return true;
  }

  // (qualifier)
  private static boolean qualified_proper_name_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_proper_name_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (qualifier )* symbol
  public static boolean qualified_symbol(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_symbol")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUALIFIED_SYMBOL, "<qualified symbol>");
    result_ = qualified_symbol_0(builder_, level_ + 1);
    result_ = result_ && symbol(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (qualifier )*
  private static boolean qualified_symbol_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_symbol_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!qualified_symbol_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qualified_symbol_0", pos_)) break;
    }
    return true;
  }

  // (qualifier )
  private static boolean qualified_symbol_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_symbol_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // UPPER "."
  static boolean qualifier(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualifier")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 2, UPPER, TOKEN_DOT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "{" record_item_binder ("," record_item_binder)* "}"
  public static boolean record_binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder")) return false;
    if (!nextTokenIs(builder_, TOKEN_LEFT_BRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && record_item_binder(builder_, level_ + 1);
    result_ = result_ && record_binder_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
    exit_section_(builder_, marker_, RECORD_BINDER, result_);
    return result_;
  }

  // ("," record_item_binder)*
  private static boolean record_binder_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!record_binder_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "record_binder_2", pos_)) break;
    }
    return true;
  }

  // "," record_item_binder
  private static boolean record_binder_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && record_item_binder(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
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
    result_ = consumeToken(builder_, TOKEN_EQUALS);
    if (!result_) result_ = consumeToken(builder_, TOKEN_COLON);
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
    result_ = consumeToken(builder_, TOKEN_EQUALS);
    if (!result_) result_ = consumeToken(builder_, TOKEN_COLON);
    return result_;
  }

  /* ********************************************************** */
  // "{" record_update_or_lable ("," record_update_or_lable)* "}"
  static boolean record_update(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update")) return false;
    if (!nextTokenIs(builder_, TOKEN_LEFT_BRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && record_update_or_lable(builder_, level_ + 1);
    result_ = result_ && record_update_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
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
    result_ = consumeToken(builder_, TOKEN_COMMA);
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
    result_ = consumeToken(builder_, TOKEN_EQUALS);
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "{" record_update_item ("," record_update_item)* "}"
  private static boolean record_update_item_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_item_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && record_update_item(builder_, level_ + 1);
    result_ = result_ && record_update_item_1_1_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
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
    result_ = consumeToken(builder_, TOKEN_COMMA);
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
    result_ = consumeToken(builder_, TOKEN_COLON);
    if (!result_) result_ = consumeToken(builder_, TOKEN_EQUALS);
    return result_;
  }

  // "{" record_update_item ("," record_update_item)* "}"
  private static boolean record_update_or_lable_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && record_update_item(builder_, level_ + 1);
    result_ = result_ && record_update_or_lable_1_0_1_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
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
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && record_update_item(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // 'nominal' | 'representational' | 'phantom'
  static boolean role(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "role")) return false;
    boolean result_;
    result_ = consumeToken(builder_, TOKEN_LOWER_NOMINAL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_REPRESENTATIONAL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_PHANTOM);
    return result_;
  }

  /* ********************************************************** */
  // row_label (',' row_label)* ['|' type]
  static boolean row(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = row_label(builder_, level_ + 1);
    result_ = result_ && row_1(builder_, level_ + 1);
    result_ = result_ && row_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (',' row_label)*
  private static boolean row_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!row_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "row_1", pos_)) break;
    }
    return true;
  }

  // ',' row_label
  private static boolean row_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "row_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && row_label(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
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
    result_ = consumeToken(builder_, TOKEN_PIPE);
    result_ = result_ && type(builder_, level_ + 1);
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
  // <<lexem (LIT_RAW_STRING | LIT_STRING)>>
  public static boolean string(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, STRING, "<string>");
    result_ = lexem(builder_, level_ + 1, PurescriptParser::string_0_0);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // LIT_RAW_STRING | LIT_STRING
  private static boolean string_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, LIT_RAW_STRING);
    if (!result_) result_ = consumeToken(builder_, LIT_STRING);
    return result_;
  }

  /* ********************************************************** */
  // SYMBOL | "(..)"
  static boolean symbol(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "symbol")) return false;
    boolean result_;
    result_ = consumeToken(builder_, SYMBOL);
    if (!result_) result_ = consumeToken(builder_, "(..)");
    return result_;
  }

  /* ********************************************************** */
  // type1 [type_hint]
  static boolean type(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type1(builder_, level_ + 1);
    result_ = result_ && type_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_hint]
  private static boolean type_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_1")) return false;
    type_hint(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // (forall type_var_binding+ ".")* type2
  static boolean type1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type1_0(builder_, level_ + 1);
    result_ = result_ && type2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (forall type_var_binding+ ".")*
  private static boolean type1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type1_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type1_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type1_0", pos_)) break;
    }
    return true;
  }

  // forall type_var_binding+ "."
  private static boolean type1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = forall(builder_, level_ + 1);
    result_ = result_ && type1_0_0_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_DOT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // type_var_binding+
  private static boolean type1_0_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type1_0_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_var_binding(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!type_var_binding(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type1_0_0_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (type4 qualified_operator)* type4 [("->" |  "=>") type1]
  static boolean type2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type2_0(builder_, level_ + 1);
    result_ = result_ && type4(builder_, level_ + 1);
    result_ = result_ && type2_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (type4 qualified_operator)*
  private static boolean type2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type2_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type2_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type2_0", pos_)) break;
    }
    return true;
  }

  // type4 qualified_operator
  private static boolean type2_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type2_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type4(builder_, level_ + 1);
    result_ = result_ && qualified_operator(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [("->" |  "=>") type1]
  private static boolean type2_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type2_2")) return false;
    type2_2_0(builder_, level_ + 1);
    return true;
  }

  // ("->" |  "=>") type1
  private static boolean type2_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type2_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type2_2_0_0(builder_, level_ + 1);
    result_ = result_ && type1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "->" |  "=>"
  private static boolean type2_2_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type2_2_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, TOKEN_RIGHT_ARROW);
    if (!result_) result_ = consumeToken(builder_, TOKEN_RIGHT_FAT_ARROW);
    return result_;
  }

  /* ********************************************************** */
  // '-' int | type_atom+
  static boolean type4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type4_0(builder_, level_ + 1);
    if (!result_) result_ = type4_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '-' int
  private static boolean type4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_OPERATOR_MINUS);
    result_ = result_ && int_$(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // type_atom+
  private static boolean type4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type4_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_atom(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!type_atom(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type4_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // wildcard
  //   | identifier
  //   | qualified_proper_name
  //   | qualified_symbol
  //   | string
  //   | int
  //   | hole_expression
  //   | "(->)"
  //   | "{" [row] "}"
  //   | "(" [row | type1 | type_kinded_atom type_hint] ")"
  static boolean type_atom(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_atom")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = wildcard(builder_, level_ + 1);
    if (!result_) result_ = identifier(builder_, level_ + 1);
    if (!result_) result_ = qualified_proper_name(builder_, level_ + 1);
    if (!result_) result_ = qualified_symbol(builder_, level_ + 1);
    if (!result_) result_ = string(builder_, level_ + 1);
    if (!result_) result_ = int_$(builder_, level_ + 1);
    if (!result_) result_ = hole_expression(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, "(->)");
    if (!result_) result_ = type_atom_8(builder_, level_ + 1);
    if (!result_) result_ = type_atom_9(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "{" [row] "}"
  private static boolean type_atom_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_atom_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && type_atom_8_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [row]
  private static boolean type_atom_8_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_atom_8_1")) return false;
    row(builder_, level_ + 1);
    return true;
  }

  // "(" [row | type1 | type_kinded_atom type_hint] ")"
  private static boolean type_atom_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_atom_9")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && type_atom_9_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [row | type1 | type_kinded_atom type_hint]
  private static boolean type_atom_9_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_atom_9_1")) return false;
    type_atom_9_1_0(builder_, level_ + 1);
    return true;
  }

  // row | type1 | type_kinded_atom type_hint
  private static boolean type_atom_9_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_atom_9_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = row(builder_, level_ + 1);
    if (!result_) result_ = type1(builder_, level_ + 1);
    if (!result_) result_ = type_atom_9_1_0_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // type_kinded_atom type_hint
  private static boolean type_atom_9_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_atom_9_1_0_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type_kinded_atom(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "type" proper_name type_var_binding_plain* "=" (type | proper_name type_atom)
  public static boolean type_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_declaration")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_TYPE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, TYPE_DECLARATION, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_TYPE);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, proper_name(builder_, level_ + 1));
    result_ = pinned_ && report_error_(builder_, type_declaration_2(builder_, level_ + 1)) && result_;
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, TOKEN_EQUALS)) && result_;
    result_ = pinned_ && type_declaration_4(builder_, level_ + 1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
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

  // type | proper_name type_atom
  private static boolean type_declaration_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_declaration_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type(builder_, level_ + 1);
    if (!result_) result_ = type_declaration_4_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // proper_name type_atom
  private static boolean type_declaration_4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_declaration_4_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && type_atom(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "::" type
  public static boolean type_hint(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_hint")) return false;
    if (!nextTokenIs(builder_, TOKEN_DOUBLE_COLON)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, TYPE_HINT, null);
    result_ = consumeToken(builder_, TOKEN_DOUBLE_COLON);
    pinned_ = result_; // pin = 1
    result_ = result_ && type(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // '_'
  //     | qualified_proper_name
  //     | qualified_symbol
  //     | int
  //     | hole_expression
  //     | '{' row '}'
  //     | '(' row ')'
  //     | '(' type1 ')'
  //     | '(' type_kinded_atom type_hint ')'
  static boolean type_kinded_atom(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_UNDERSCORE);
    if (!result_) result_ = qualified_proper_name(builder_, level_ + 1);
    if (!result_) result_ = qualified_symbol(builder_, level_ + 1);
    if (!result_) result_ = int_$(builder_, level_ + 1);
    if (!result_) result_ = hole_expression(builder_, level_ + 1);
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
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && row(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' row ')'
  private static boolean type_kinded_atom_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && row(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' type1 ')'
  private static boolean type_kinded_atom_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && type1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' type_kinded_atom type_hint ')'
  private static boolean type_kinded_atom_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && type_kinded_atom(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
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
    result_ = consumeToken(builder_, TOKEN_OPERATOR_AT);
    result_ = result_ && identifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' identifier type_hint ')'
  private static boolean type_var_binding_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && identifier(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' '@' identifier type_hint ')'
  private static boolean type_var_binding_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_LEFT_PAREN, TOKEN_OPERATOR_AT);
    result_ = result_ && identifier(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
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
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && value_signature(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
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
  // "where" let_binding+
  public static boolean where_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "where_body")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_WHERE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, WHERE_BODY, null);
    result_ = consumeToken(builder_, TOKEN_LOWER_WHERE);
    pinned_ = result_; // pin = 1
    result_ = result_ && where_body_1(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // let_binding+
  private static boolean where_body_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "where_body_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = let_binding(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!let_binding(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "where_body_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "_"
  public static boolean wildcard(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "wildcard")) return false;
    if (!nextTokenIs(builder_, TOKEN_UNDERSCORE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_UNDERSCORE);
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
  // 4: POSTFIX(at_expression)
  // 5: BINARY(call_expression)
  // 6: POSTFIX(record_update_expression) ATOM(if_expression) ATOM(do_expression) PREFIX(ado_expression)
  //    PREFIX(lambda_expression) ATOM(let_expression) ATOM(case_expression) ATOM(wildcard_expression)
  //    ATOM(hole_expression) ATOM(qualified_identifier_expression) ATOM(qualified_proper_name_expression) ATOM(symbol_expression)
  //    ATOM(boolean_expression) ATOM(char_expression) ATOM(string_expression) ATOM(number_expression)
  //    ATOM(array_expression) ATOM(record_expression) PREFIX(parenthesis_expression)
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
      else if (priority_ < 1 && qualified_operator(builder_, level_ + 1)) {
        while (true) {
          result_ = report_error_(builder_, expression(builder_, level_, 1));
          if (!qualified_operator(builder_, level_ + 1)) break;
        }
        exit_section_(builder_, level_, marker_, OPERATOR_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 2 && consumeTokenSmart(builder_, TOKEN_TICK)) {
        result_ = report_error_(builder_, expression(builder_, level_, 2));
        result_ = backtick_expression_1(builder_, level_ + 1) && result_;
        exit_section_(builder_, level_, marker_, BACKTICK_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 4 && at_expression_0(builder_, level_ + 1)) {
        result_ = true;
        exit_section_(builder_, level_, marker_, AT_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 5 && call_expression_0(builder_, level_ + 1)) {
        result_ = expression(builder_, level_, 5);
        exit_section_(builder_, level_, marker_, CALL_EXPRESSION, result_, true, null);
      }
      else if (priority_ < 6 && record_update(builder_, level_ + 1)) {
        result_ = true;
        exit_section_(builder_, level_, marker_, RECORD_UPDATE_EXPRESSION, result_, true, null);
      }
      else {
        exit_section_(builder_, level_, marker_, null, false, false, null);
        break;
      }
    }
    return result_;
  }

  // "`" expression
  private static boolean backtick_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "backtick_expression_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_TICK);
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  public static boolean minus_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "minus_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_OPERATOR_MINUS)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null);
    result_ = consumeTokenSmart(builder_, TOKEN_OPERATOR_MINUS);
    pinned_ = result_;
    result_ = pinned_ && expression(builder_, level_, 3);
    exit_section_(builder_, level_, marker_, MINUS_EXPRESSION, result_, pinned_, null);
    return result_ || pinned_;
  }

  // "@"  type_atom
  private static boolean at_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "at_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, TOKEN_OPERATOR_AT);
    result_ = result_ && type_atom(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // &expression
  private static boolean call_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "call_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _AND_);
    result_ = expression(builder_, level_ + 1, -1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // 'if' expression 'then' expression 'else' expression
  public static boolean if_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "if_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_LOWER_IF)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IF_EXPRESSION, null);
    result_ = consumeTokenSmart(builder_, TOKEN_LOWER_IF);
    pinned_ = result_; // pin = 1
    result_ = result_ && report_error_(builder_, expression(builder_, level_ + 1, -1));
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, TOKEN_LOWER_THEN)) && result_;
    result_ = pinned_ && report_error_(builder_, expression(builder_, level_ + 1, -1)) && result_;
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, TOKEN_LOWER_ELSE)) && result_;
    result_ = pinned_ && expression(builder_, level_ + 1, -1) && result_;
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // do_block
  public static boolean do_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_LOWER_DO)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = do_block(builder_, level_ + 1);
    exit_section_(builder_, marker_, DO_EXPRESSION, result_);
    return result_;
  }

  public static boolean ado_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ado_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_LOWER_ADO)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null);
    result_ = ado_expression_0(builder_, level_ + 1);
    pinned_ = result_;
    result_ = pinned_ && expression(builder_, level_, -1);
    exit_section_(builder_, level_, marker_, ADO_EXPRESSION, result_, pinned_, null);
    return result_ || pinned_;
  }

  // ado_block 'in'
  private static boolean ado_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ado_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ado_block(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_IN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  public static boolean lambda_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lambda_expression")) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null);
    result_ = lambda_expression_0(builder_, level_ + 1);
    pinned_ = result_;
    result_ = pinned_ && expression(builder_, level_, -1);
    exit_section_(builder_, level_, marker_, LAMBDA_EXPRESSION, result_, pinned_, null);
    return result_ || pinned_;
  }

  // '\\' binder_atom+ '->'
  private static boolean lambda_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "lambda_expression_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, "\\\\");
    result_ = result_ && lambda_expression_0_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_ARROW);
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

  // 'let' let_binding* 'in' expression
  public static boolean let_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_LOWER_LET)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, TOKEN_LOWER_LET);
    result_ = result_ && let_expression_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_IN);
    result_ = result_ && expression(builder_, level_ + 1, -1);
    exit_section_(builder_, marker_, LET_EXPRESSION, result_);
    return result_;
  }

  // let_binding*
  private static boolean let_expression_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_expression_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!let_binding(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "let_expression_1", pos_)) break;
    }
    return true;
  }

  // case_head case_body
  public static boolean case_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_LOWER_CASE)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CASE_EXPRESSION, null);
    result_ = case_head(builder_, level_ + 1);
    pinned_ = result_; // pin = 1
    result_ = result_ && case_body(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  // '_'
  public static boolean wildcard_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "wildcard_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_UNDERSCORE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, TOKEN_UNDERSCORE);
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

  // (qualifier)* identifier
  public static boolean qualified_identifier_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_identifier_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUALIFIED_IDENTIFIER_EXPRESSION, "<qualified identifier expression>");
    result_ = qualified_identifier_expression_0(builder_, level_ + 1);
    result_ = result_ && identifier(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (qualifier)*
  private static boolean qualified_identifier_expression_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_identifier_expression_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!qualified_identifier_expression_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qualified_identifier_expression_0", pos_)) break;
    }
    return true;
  }

  // (qualifier)
  private static boolean qualified_identifier_expression_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_identifier_expression_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qualifier(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // qualified_proper_name
  public static boolean qualified_proper_name_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qualified_proper_name_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUALIFIED_PROPER_NAME_EXPRESSION, "<qualified proper name expression>");
    result_ = qualified_proper_name(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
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
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, BOOLEAN_EXPRESSION, "<boolean expression>");
    result_ = boolean_$(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // char
  public static boolean char_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "char_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, CHAR_EXPRESSION, "<char expression>");
    result_ = char_$(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // string
  public static boolean string_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, STRING_EXPRESSION, "<string expression>");
    result_ = string(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // number
  public static boolean number_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "number_expression")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, NUMBER_EXPRESSION, "<number expression>");
    result_ = number(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // '[' (expression ',')* ']'
  public static boolean array_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "array_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_LEFT_SQUARE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, TOKEN_LEFT_SQUARE);
    result_ = result_ && array_expression_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_SQUARE);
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
    result_ = result_ && consumeToken(builder_, TOKEN_COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '{' (record_label ',')* '}'
  public static boolean record_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_LEFT_BRACE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokenSmart(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && record_expression_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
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
    result_ = result_ && consumeToken(builder_, TOKEN_COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  public static boolean parenthesis_expression(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "parenthesis_expression")) return false;
    if (!nextTokenIsSmart(builder_, TOKEN_LEFT_PAREN)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, null);
    result_ = consumeTokenSmart(builder_, TOKEN_LEFT_PAREN);
    pinned_ = result_;
    result_ = pinned_ && expression(builder_, level_, -1);
    result_ = pinned_ && report_error_(builder_, consumeToken(builder_, TOKEN_RIGHT_PAREN)) && result_;
    exit_section_(builder_, level_, marker_, PARENTHESIS_EXPRESSION, result_, pinned_, null);
    return result_ || pinned_;
  }

  static final Parser END_parser_ = (builder_, level_) -> consumeToken(builder_, END);
  static final Parser LIT_CHAR_parser_ = (builder_, level_) -> consumeToken(builder_, LIT_CHAR);
  static final Parser LIT_INT_parser_ = (builder_, level_) -> consumeToken(builder_, LIT_INT);
  static final Parser TOKEN_COMMA_parser_ = (builder_, level_) -> consumeToken(builder_, TOKEN_COMMA);
  static final Parser TOKEN_DOT_parser_ = (builder_, level_) -> consumeToken(builder_, TOKEN_DOT);
  static final Parser TOKEN_LEFT_PAREN_parser_ = (builder_, level_) -> consumeToken(builder_, TOKEN_LEFT_PAREN);
  static final Parser TOKEN_RIGHT_PAREN_parser_ = (builder_, level_) -> consumeToken(builder_, TOKEN_RIGHT_PAREN);
  static final Parser UPPER_parser_ = (builder_, level_) -> consumeToken(builder_, UPPER);
}
