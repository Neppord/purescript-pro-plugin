// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen;

import com.intellij.lang.PsiBuilder;
import com.intellij.lang.PsiBuilder.Marker;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import static com.intellij.lang.parser.GeneratedParserUtilBase.*;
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
    builder_ = adapt_builder_(root_, builder_, this, null);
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

  /* ********************************************************** */
  // "ado" do_statement*
  static boolean ado_block(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ado_block")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_ADO)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_ADO);
    result_ = result_ && ado_block_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // do_statement*
  private static boolean ado_block_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ado_block_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!do_statement(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "ado_block_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // '_'
  //      |   ident ['@' binder_atom]
  //      |   qual_proper_name
  //      |   boolean
  //      |   char
  //      |   string
  //      |   number
  //      |   '[' (binder ',')*  ']'
  //      |   '{' (record_binder ',')* '}'
  //      |   '(' binder ')'
  static boolean binder_atom(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_UNDERSCORE);
    if (!result_) result_ = binder_atom_1(builder_, level_ + 1);
    if (!result_) result_ = qual_proper_name(builder_, level_ + 1);
    if (!result_) result_ = boolean_$(builder_, level_ + 1);
    if (!result_) result_ = char_$(builder_, level_ + 1);
    if (!result_) result_ = string(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, NUMBER);
    if (!result_) result_ = binder_atom_7(builder_, level_ + 1);
    if (!result_) result_ = binder_atom_8(builder_, level_ + 1);
    if (!result_) result_ = parseTokens(builder_, 0, TOKEN_LEFT_PAREN, BINDER, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ident ['@' binder_atom]
  private static boolean binder_atom_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ident(builder_, level_ + 1);
    result_ = result_ && binder_atom_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ['@' binder_atom]
  private static boolean binder_atom_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_1_1")) return false;
    binder_atom_1_1_0(builder_, level_ + 1);
    return true;
  }

  // '@' binder_atom
  private static boolean binder_atom_1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_1_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_OPERATOR_AT);
    result_ = result_ && binder_atom(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '[' (binder ',')*  ']'
  private static boolean binder_atom_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_SQUARE);
    result_ = result_ && binder_atom_7_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_SQUARE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (binder ',')*
  private static boolean binder_atom_7_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_7_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!binder_atom_7_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "binder_atom_7_1", pos_)) break;
    }
    return true;
  }

  // binder ','
  private static boolean binder_atom_7_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_7_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, BINDER, TOKEN_COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '{' (record_binder ',')* '}'
  private static boolean binder_atom_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && binder_atom_8_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (record_binder ',')*
  private static boolean binder_atom_8_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_8_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!binder_atom_8_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "binder_atom_8_1", pos_)) break;
    }
    return true;
  }

  // record_binder ','
  private static boolean binder_atom_8_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "binder_atom_8_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_binder(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "true" | "false"
  static boolean boolean_$(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "boolean_$")) return false;
    if (!nextTokenIs(builder_, "", TOKEN_LOWER_FALSE, TOKEN_LOWER_TRUE)) return false;
    boolean result_;
    result_ = consumeToken(builder_, TOKEN_LOWER_TRUE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_FALSE);
    return result_;
  }

  /* ********************************************************** */
  // binder1 ("," binder1)* guarded_case
  static boolean case_branch(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch")) return false;
    if (!nextTokenIs(builder_, BINDER1)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, BINDER1);
    result_ = result_ && case_branch_1(builder_, level_ + 1);
    result_ = result_ && guarded_case(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," binder1)*
  private static boolean case_branch_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!case_branch_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "case_branch_1", pos_)) break;
    }
    return true;
  }

  // "," binder1
  private static boolean case_branch_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "case_branch_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_COMMA, BINDER1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // LIT_CHAR
  static boolean char_$(PsiBuilder builder_, int level_) {
    return consumeToken(builder_, LIT_CHAR);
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
    if (!nextTokenIs(builder_, UPPER)) return false;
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
    if (!nextTokenIs(builder_, UPPER)) return false;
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
  //     | value_signature
  //     | value_declaration
  //     | fixity
  //     | "foreign" "import" value_signature
  //     | "foreign" "import" "data" proper_name type_hint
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
    if (!result_) result_ = value_signature(builder_, level_ + 1);
    if (!result_) result_ = value_declaration(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, FIXITY);
    if (!result_) result_ = decl_13(builder_, level_ + 1);
    if (!result_) result_ = decl_14(builder_, level_ + 1);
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

  // "foreign" "import" value_signature
  private static boolean decl_13(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_13")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_LOWER_FOREIGN, TOKEN_LOWER_IMPORT);
    result_ = result_ && value_signature(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "foreign" "import" "data" proper_name type_hint
  private static boolean decl_14(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "decl_14")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_LOWER_FOREIGN, TOKEN_LOWER_IMPORT, TOKEN_LOWER_DATA);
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
  // "do" do_statement*
  static boolean do_block(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_block")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_DO)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_DO);
    result_ = result_ && do_block_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // do_statement*
  private static boolean do_block_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_block_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!do_statement(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "do_block_1", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // "let" let_binding*
  //   | binder "<-" expr
  //   | expr
  static boolean do_statement(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_statement")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = do_statement_0(builder_, level_ + 1);
    if (!result_) result_ = do_statement_1(builder_, level_ + 1);
    if (!result_) result_ = expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "let" let_binding*
  private static boolean do_statement_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_statement_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_LET);
    result_ = result_ && do_statement_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // let_binding*
  private static boolean do_statement_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_statement_0_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!let_binding(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "do_statement_0_1", pos_)) break;
    }
    return true;
  }

  // binder "<-" expr
  private static boolean do_statement_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "do_statement_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, BINDER, TOKEN_LEFT_ARROW);
    result_ = result_ && expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // ident
  //   | symbol
  //   | proper_name [data_members]
  //   | "type" symbol
  //   | "class" proper_name
  //   | "module" module_name
  public static boolean export(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, EXPORT, "<export>");
    result_ = ident(builder_, level_ + 1);
    if (!result_) result_ = symbol(builder_, level_ + 1);
    if (!result_) result_ = export_2(builder_, level_ + 1);
    if (!result_) result_ = export_3(builder_, level_ + 1);
    if (!result_) result_ = export_4(builder_, level_ + 1);
    if (!result_) result_ = export_5(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // proper_name [data_members]
  private static boolean export_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && export_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [data_members]
  private static boolean export_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_2_1")) return false;
    data_members(builder_, level_ + 1);
    return true;
  }

  // "type" symbol
  private static boolean export_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_TYPE);
    result_ = result_ && symbol(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "class" proper_name
  private static boolean export_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_CLASS);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "module" module_name
  private static boolean export_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_MODULE);
    result_ = result_ && module_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // ["(" export ("," export)* ")"]
  static boolean exports(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports")) return false;
    exports_0(builder_, level_ + 1);
    return true;
  }

  // "(" export ("," export)* ")"
  private static boolean exports_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && export(builder_, level_ + 1);
    result_ = result_ && exports_0_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," export)*
  private static boolean exports_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!exports_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "exports_0_2", pos_)) break;
    }
    return true;
  }

  // "," export
  private static boolean exports_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "exports_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && export(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expr1 [type_hint]
  static boolean expr(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr1(builder_, level_ + 1);
    result_ = result_ && expr_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [type_hint]
  private static boolean expr_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_1")) return false;
    type_hint(builder_, level_ + 1);
    return true;
  }

  /* ********************************************************** */
  // expr2 (qual_op expr2)*
  static boolean expr1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr2(builder_, level_ + 1);
    result_ = result_ && expr1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (qual_op expr2)*
  private static boolean expr1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr1_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr1_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr1_1", pos_)) break;
    }
    return true;
  }

  // qual_op expr2
  private static boolean expr1_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr1_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qual_op(builder_, level_ + 1);
    result_ = result_ && expr2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expr3 ("`" expr_backtick "`" expr3)*
  static boolean expr2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr3(builder_, level_ + 1);
    result_ = result_ && expr2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("`" expr_backtick "`" expr3)*
  private static boolean expr2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr2_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr2_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr2_1", pos_)) break;
    }
    return true;
  }

  // "`" expr_backtick "`" expr3
  private static boolean expr2_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr2_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_TICK);
    result_ = result_ && expr_backtick(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_TICK);
    result_ = result_ && expr3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "-"* expr4
  static boolean expr3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr3_0(builder_, level_ + 1);
    result_ = result_ && expr4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "-"*
  private static boolean expr3_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr3_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!consumeToken(builder_, TOKEN_OPERATOR_MINUS)) break;
      if (!empty_element_parsed_guard_(builder_, "expr3_0", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // expr5+ ("@" type_atom)*
  static boolean expr4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr4_0(builder_, level_ + 1);
    result_ = result_ && expr4_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // expr5+
  private static boolean expr4_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr4_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr5(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!expr5(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr4_0", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("@" type_atom)*
  private static boolean expr4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr4_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr4_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr4_1", pos_)) break;
    }
    return true;
  }

  // "@" type_atom
  private static boolean expr4_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr4_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_OPERATOR_AT);
    result_ = result_ && type_atom(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expr6
  //       | 'if' expr 'then' expr 'else' expr
  //       | do_block
  //       | ado_block 'in' expr
  //       | '\\' binder_atom+ '->' expr
  //       | 'let' let_binding* 'in' expr
  //       | 'case' expr (',' expr)* 'of' case_branch*
  //       | 'case' expr (',' expr)* 'of' binder1 (',' binder1)* '->' expr_where
  //       | 'case' expr (',' expr)* 'of' binder1 (',' binder1)* guarded_case
  static boolean expr5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr6(builder_, level_ + 1);
    if (!result_) result_ = expr5_1(builder_, level_ + 1);
    if (!result_) result_ = do_block(builder_, level_ + 1);
    if (!result_) result_ = expr5_3(builder_, level_ + 1);
    if (!result_) result_ = expr5_4(builder_, level_ + 1);
    if (!result_) result_ = expr5_5(builder_, level_ + 1);
    if (!result_) result_ = expr5_6(builder_, level_ + 1);
    if (!result_) result_ = expr5_7(builder_, level_ + 1);
    if (!result_) result_ = expr5_8(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // 'if' expr 'then' expr 'else' expr
  private static boolean expr5_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_IF);
    result_ = result_ && expr(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_THEN);
    result_ = result_ && expr(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_ELSE);
    result_ = result_ && expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ado_block 'in' expr
  private static boolean expr5_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ado_block(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_IN);
    result_ = result_ && expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '\\' binder_atom+ '->' expr
  private static boolean expr5_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_4")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, "\\\\");
    result_ = result_ && expr5_4_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_ARROW);
    result_ = result_ && expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // binder_atom+
  private static boolean expr5_4_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_4_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder_atom(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!binder_atom(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr5_4_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // 'let' let_binding* 'in' expr
  private static boolean expr5_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_5")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_LET);
    result_ = result_ && expr5_5_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_IN);
    result_ = result_ && expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // let_binding*
  private static boolean expr5_5_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_5_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!let_binding(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr5_5_1", pos_)) break;
    }
    return true;
  }

  // 'case' expr (',' expr)* 'of' case_branch*
  private static boolean expr5_6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_CASE);
    result_ = result_ && expr(builder_, level_ + 1);
    result_ = result_ && expr5_6_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_OF);
    result_ = result_ && expr5_6_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (',' expr)*
  private static boolean expr5_6_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_6_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr5_6_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr5_6_2", pos_)) break;
    }
    return true;
  }

  // ',' expr
  private static boolean expr5_6_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_6_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // case_branch*
  private static boolean expr5_6_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_6_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!case_branch(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr5_6_4", pos_)) break;
    }
    return true;
  }

  // 'case' expr (',' expr)* 'of' binder1 (',' binder1)* '->' expr_where
  private static boolean expr5_7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_CASE);
    result_ = result_ && expr(builder_, level_ + 1);
    result_ = result_ && expr5_7_2(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, TOKEN_LOWER_OF, BINDER1);
    result_ = result_ && expr5_7_5(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_ARROW);
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (',' expr)*
  private static boolean expr5_7_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_7_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr5_7_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr5_7_2", pos_)) break;
    }
    return true;
  }

  // ',' expr
  private static boolean expr5_7_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_7_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (',' binder1)*
  private static boolean expr5_7_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_7_5")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr5_7_5_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr5_7_5", pos_)) break;
    }
    return true;
  }

  // ',' binder1
  private static boolean expr5_7_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_7_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_COMMA, BINDER1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // 'case' expr (',' expr)* 'of' binder1 (',' binder1)* guarded_case
  private static boolean expr5_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_CASE);
    result_ = result_ && expr(builder_, level_ + 1);
    result_ = result_ && expr5_8_2(builder_, level_ + 1);
    result_ = result_ && consumeTokens(builder_, 0, TOKEN_LOWER_OF, BINDER1);
    result_ = result_ && expr5_8_5(builder_, level_ + 1);
    result_ = result_ && guarded_case(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (',' expr)*
  private static boolean expr5_8_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_8_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr5_8_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr5_8_2", pos_)) break;
    }
    return true;
  }

  // ',' expr
  private static boolean expr5_8_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_8_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (',' binder1)*
  private static boolean expr5_8_5(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_8_5")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr5_8_5_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr5_8_5", pos_)) break;
    }
    return true;
  }

  // ',' binder1
  private static boolean expr5_8_5_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr5_8_5_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_COMMA, BINDER1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expr7  ["{" record_update_or_lable ("," record_update_or_lable)* "}"]
  static boolean expr6(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr6")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr7(builder_, level_ + 1);
    result_ = result_ && expr6_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["{" record_update_or_lable ("," record_update_or_lable)* "}"]
  private static boolean expr6_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr6_1")) return false;
    expr6_1_0(builder_, level_ + 1);
    return true;
  }

  // "{" record_update_or_lable ("," record_update_or_lable)* "}"
  private static boolean expr6_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr6_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && record_update_or_lable(builder_, level_ + 1);
    result_ = result_ && expr6_1_0_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," record_update_or_lable)*
  private static boolean expr6_1_0_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr6_1_0_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr6_1_0_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr6_1_0_2", pos_)) break;
    }
    return true;
  }

  // "," record_update_or_lable
  private static boolean expr6_1_0_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr6_1_0_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && record_update_or_lable(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expr_atom ("." label)*
  static boolean expr7(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr7")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr_atom(builder_, level_ + 1);
    result_ = result_ && expr7_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("." label)*
  private static boolean expr7_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr7_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr7_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr7_1", pos_)) break;
    }
    return true;
  }

  // "." label
  private static boolean expr7_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr7_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_DOT);
    result_ = result_ && label(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // '_'
  //     | hole
  //     | qual_ident
  //     | qual_proper_name
  //     | qual_symbol
  //     | boolean
  //     | char
  //     | string
  //     | number
  //     | '[' (expr ',')* ']'
  //     | '{' (record_label ',')* '}'
  //     | '(' expr ')'
  static boolean expr_atom(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_atom")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_UNDERSCORE);
    if (!result_) result_ = hole(builder_, level_ + 1);
    if (!result_) result_ = qual_ident(builder_, level_ + 1);
    if (!result_) result_ = qual_proper_name(builder_, level_ + 1);
    if (!result_) result_ = qual_symbol(builder_, level_ + 1);
    if (!result_) result_ = boolean_$(builder_, level_ + 1);
    if (!result_) result_ = char_$(builder_, level_ + 1);
    if (!result_) result_ = string(builder_, level_ + 1);
    if (!result_) result_ = consumeToken(builder_, NUMBER);
    if (!result_) result_ = expr_atom_9(builder_, level_ + 1);
    if (!result_) result_ = expr_atom_10(builder_, level_ + 1);
    if (!result_) result_ = expr_atom_11(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '[' (expr ',')* ']'
  private static boolean expr_atom_9(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_atom_9")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_SQUARE);
    result_ = result_ && expr_atom_9_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_SQUARE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (expr ',')*
  private static boolean expr_atom_9_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_atom_9_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr_atom_9_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr_atom_9_1", pos_)) break;
    }
    return true;
  }

  // expr ','
  private static boolean expr_atom_9_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_atom_9_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '{' (record_label ',')* '}'
  private static boolean expr_atom_10(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_atom_10")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && expr_atom_10_1(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (record_label ',')*
  private static boolean expr_atom_10_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_atom_10_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr_atom_10_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr_atom_10_1", pos_)) break;
    }
    return true;
  }

  // record_label ','
  private static boolean expr_atom_10_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_atom_10_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_label(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_COMMA);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' expr ')'
  private static boolean expr_atom_11(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_atom_11")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && expr(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expr3 (qual_op expr3)*
  static boolean expr_backtick(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_backtick")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr3(builder_, level_ + 1);
    result_ = result_ && expr_backtick_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (qual_op expr3)*
  private static boolean expr_backtick_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_backtick_1")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!expr_backtick_1_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr_backtick_1", pos_)) break;
    }
    return true;
  }

  // qual_op expr3
  private static boolean expr_backtick_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_backtick_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qual_op(builder_, level_ + 1);
    result_ = result_ && expr3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // expr ["where" let_binding+]
  static boolean expr_where(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_where")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = expr(builder_, level_ + 1);
    result_ = result_ && expr_where_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["where" let_binding+]
  private static boolean expr_where_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_where_1")) return false;
    expr_where_1_0(builder_, level_ + 1);
    return true;
  }

  // "where" let_binding+
  private static boolean expr_where_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_where_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_WHERE);
    result_ = result_ && expr_where_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // let_binding+
  private static boolean expr_where_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "expr_where_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = let_binding(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!let_binding(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "expr_where_1_0_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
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
  // ident* "->" ident+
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

  // ident*
  private static boolean fundep_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fundep_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!ident(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "fundep_0", pos_)) break;
    }
    return true;
  }

  // ident+
  private static boolean fundep_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "fundep_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ident(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!ident(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "fundep_2", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "|" expr1 ("," expr1)*
  static boolean guard(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guard")) return false;
    if (!nextTokenIs(builder_, TOKEN_PIPE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_PIPE);
    result_ = result_ && expr1(builder_, level_ + 1);
    result_ = result_ && guard_2(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," expr1)*
  private static boolean guard_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guard_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!guard_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "guard_2", pos_)) break;
    }
    return true;
  }

  // "," expr1
  private static boolean guard_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guard_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && expr1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // "->" expr_where | guarded_case_expr+
  static boolean guarded_case(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_case")) return false;
    if (!nextTokenIs(builder_, "", TOKEN_PIPE, TOKEN_RIGHT_ARROW)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = guarded_case_0(builder_, level_ + 1);
    if (!result_) result_ = guarded_case_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "->" expr_where
  private static boolean guarded_case_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_case_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_RIGHT_ARROW);
    result_ = result_ && expr_where(builder_, level_ + 1);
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
  // guard "->" expr_where
  static boolean guarded_case_expr(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "guarded_case_expr")) return false;
    if (!nextTokenIs(builder_, TOKEN_PIPE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = guard(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_ARROW);
    result_ = result_ && expr_where(builder_, level_ + 1);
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
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = guard(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_EQUALS);
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // ident "?"
  static boolean hole(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "hole")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ident(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, "?");
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // LOWER | "as" | "hiding" | "role" | "nominal" | "representational" | "phantom"
  public static boolean ident(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "ident")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IDENT, "<ident>");
    result_ = consumeToken(builder_, LOWER);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_AS);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_HIDING);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_ROLE);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_NOMINAL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_REPRESENTATIONAL);
    if (!result_) result_ = consumeToken(builder_, TOKEN_LOWER_PHANTOM);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // ident
  //      | symbol
  //      | proper_name [data_members]
  //      | "type" symbol
  //      | "class" proper_name
  public static boolean import_$(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_$")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, IMPORT, "<import $>");
    result_ = ident(builder_, level_ + 1);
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
  public static boolean instance_binding(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_binding")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, INSTANCE_BINDING, "<instance binding>");
    result_ = value_signature(builder_, level_ + 1);
    if (!result_) result_ = value_declaration(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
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
  // "instance" [ident "::"] [constraints "=>"] instance_name instance_arguments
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

  // [ident "::"]
  private static boolean instance_head_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head_1")) return false;
    instance_head_1_0(builder_, level_ + 1);
    return true;
  }

  // ident "::"
  private static boolean instance_head_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_head_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ident(builder_, level_ + 1);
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
  // qual_proper_name
  public static boolean instance_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "instance_name")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qual_proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, INSTANCE_NAME, result_);
    return result_;
  }

  /* ********************************************************** */
  // LIT_INT
  static boolean int_$(PsiBuilder builder_, int level_) {
    return consumeToken(builder_, LIT_INT);
  }

  /* ********************************************************** */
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
  static boolean label(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "label")) return false;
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
  // ident '::' type
  //     | ident guarded_decl
  //     | ident binder_atom+ guarded_decl
  //     | binder1 '=' expr_where
  static boolean let_binding(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_binding")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = let_binding_0(builder_, level_ + 1);
    if (!result_) result_ = let_binding_1(builder_, level_ + 1);
    if (!result_) result_ = let_binding_2(builder_, level_ + 1);
    if (!result_) result_ = let_binding_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ident '::' type
  private static boolean let_binding_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_binding_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ident(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_DOUBLE_COLON);
    result_ = result_ && type(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ident guarded_decl
  private static boolean let_binding_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_binding_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ident(builder_, level_ + 1);
    result_ = result_ && guarded_decl(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ident binder_atom+ guarded_decl
  private static boolean let_binding_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_binding_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ident(builder_, level_ + 1);
    result_ = result_ && let_binding_2_1(builder_, level_ + 1);
    result_ = result_ && guarded_decl(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // binder_atom+
  private static boolean let_binding_2_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_binding_2_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = binder_atom(builder_, level_ + 1);
    while (result_) {
      int pos_ = current_position_(builder_);
      if (!binder_atom(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "let_binding_2_1", pos_)) break;
    }
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // binder1 '=' expr_where
  private static boolean let_binding_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "let_binding_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, BINDER1, TOKEN_EQUALS);
    result_ = result_ && expr_where(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (decl ["else"])*
  public static boolean module_body(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_body")) return false;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MODULE_BODY, "<module body>");
    while (true) {
      int pos_ = current_position_(builder_);
      if (!module_body_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "module_body", pos_)) break;
    }
    exit_section_(builder_, level_, marker_, true, false, null);
    return true;
  }

  // decl ["else"]
  private static boolean module_body_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_body_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = decl(builder_, level_ + 1);
    result_ = result_ && module_body_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ["else"]
  private static boolean module_body_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_body_0_1")) return false;
    consumeToken(builder_, TOKEN_LOWER_ELSE);
    return true;
  }

  /* ********************************************************** */
  // "module" module_name exports "where" import_decl*
  public static boolean module_header(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_header")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_MODULE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_MODULE);
    result_ = result_ && module_name(builder_, level_ + 1);
    result_ = result_ && exports(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_WHERE);
    result_ = result_ && module_header_4(builder_, level_ + 1);
    exit_section_(builder_, marker_, MODULE_HEADER, result_);
    return result_;
  }

  // import_decl*
  private static boolean module_header_4(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_header_4")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!import_decl(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "module_header_4", pos_)) break;
    }
    return true;
  }

  /* ********************************************************** */
  // UPPER ("." UPPER)*
  public static boolean module_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_name")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, UPPER);
    result_ = result_ && module_name_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, MODULE_NAME, result_);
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
    result_ = consumeTokens(builder_, 0, TOKEN_DOT, UPPER);
    exit_section_(builder_, marker_, null, result_);
    return result_;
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
  // OPERATOR | '<=' | '-' | ':'
  public static boolean op(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "op")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, OP, "<op>");
    result_ = consumeToken(builder_, OPERATOR);
    if (!result_) result_ = consumeToken(builder_, "<=");
    if (!result_) result_ = consumeToken(builder_, TOKEN_OPERATOR_MINUS);
    if (!result_) result_ = consumeToken(builder_, TOKEN_COLON);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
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
  // module_header module_body
  static boolean purescript_file(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "purescript_file")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_MODULE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = module_header(builder_, level_ + 1);
    result_ = result_ && module_body(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (UPPER ".")* ident
  public static boolean qual_ident(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_ident")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUAL_IDENT, "<qual ident>");
    result_ = qual_ident_0(builder_, level_ + 1);
    result_ = result_ && ident(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (UPPER ".")*
  private static boolean qual_ident_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_ident_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!qual_ident_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qual_ident_0", pos_)) break;
    }
    return true;
  }

  // UPPER "."
  private static boolean qual_ident_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_ident_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, UPPER, TOKEN_DOT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (UPPER "." )* op
  public static boolean qual_op(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_op")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUAL_OP, "<qual op>");
    result_ = qual_op_0(builder_, level_ + 1);
    result_ = result_ && op(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (UPPER "." )*
  private static boolean qual_op_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_op_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!qual_op_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qual_op_0", pos_)) break;
    }
    return true;
  }

  // UPPER "."
  private static boolean qual_op_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_op_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, UPPER, TOKEN_DOT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (UPPER ".")* proper_name
  public static boolean qual_proper_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_proper_name")) return false;
    if (!nextTokenIs(builder_, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = qual_proper_name_0(builder_, level_ + 1);
    result_ = result_ && proper_name(builder_, level_ + 1);
    exit_section_(builder_, marker_, QUAL_PROPER_NAME, result_);
    return result_;
  }

  // (UPPER ".")*
  private static boolean qual_proper_name_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_proper_name_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!qual_proper_name_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qual_proper_name_0", pos_)) break;
    }
    return true;
  }

  // UPPER "."
  private static boolean qual_proper_name_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_proper_name_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, UPPER, TOKEN_DOT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // (UPPER "." )* symbol
  public static boolean qual_symbol(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_symbol")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, QUAL_SYMBOL, "<qual symbol>");
    result_ = qual_symbol_0(builder_, level_ + 1);
    result_ = result_ && symbol(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  // (UPPER "." )*
  private static boolean qual_symbol_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_symbol_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!qual_symbol_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "qual_symbol_0", pos_)) break;
    }
    return true;
  }

  // UPPER "."
  private static boolean qual_symbol_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "qual_symbol_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, UPPER, TOKEN_DOT);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // label [('=' | ':') binder]
  static boolean record_binder(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = label(builder_, level_ + 1);
    result_ = result_ && record_binder_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [('=' | ':') binder]
  private static boolean record_binder_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder_1")) return false;
    record_binder_1_0(builder_, level_ + 1);
    return true;
  }

  // ('=' | ':') binder
  private static boolean record_binder_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_binder_1_0_0(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, BINDER);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '=' | ':'
  private static boolean record_binder_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_binder_1_0_0")) return false;
    boolean result_;
    result_ = consumeToken(builder_, TOKEN_EQUALS);
    if (!result_) result_ = consumeToken(builder_, TOKEN_COLON);
    return result_;
  }

  /* ********************************************************** */
  // label [("=" | ":") expr]
  static boolean record_label(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_label")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = label(builder_, level_ + 1);
    result_ = result_ && record_label_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // [("=" | ":") expr]
  private static boolean record_label_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_label_1")) return false;
    record_label_1_0(builder_, level_ + 1);
    return true;
  }

  // ("=" | ":") expr
  private static boolean record_label_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_label_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_label_1_0_0(builder_, level_ + 1);
    result_ = result_ && expr(builder_, level_ + 1);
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
  // label ("=" expr | "{" record_update ("," record_update)* "}")
  static boolean record_update(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = label(builder_, level_ + 1);
    result_ = result_ && record_update_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "=" expr | "{" record_update ("," record_update)* "}"
  private static boolean record_update_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_update_1_0(builder_, level_ + 1);
    if (!result_) result_ = record_update_1_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "=" expr
  private static boolean record_update_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_EQUALS);
    result_ = result_ && expr(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // "{" record_update ("," record_update)* "}"
  private static boolean record_update_1_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_1_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && record_update(builder_, level_ + 1);
    result_ = result_ && record_update_1_1_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," record_update)*
  private static boolean record_update_1_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_1_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!record_update_1_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "record_update_1_1_2", pos_)) break;
    }
    return true;
  }

  // "," record_update
  private static boolean record_update_1_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_1_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && record_update(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // label
  //   [ (":" | "=") expr
  //   | "{" record_update ("," record_update)* "}"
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

  // [ (":" | "=") expr
  //   | "{" record_update ("," record_update)* "}"
  //   ]
  private static boolean record_update_or_lable_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1")) return false;
    record_update_or_lable_1_0(builder_, level_ + 1);
    return true;
  }

  // (":" | "=") expr
  //   | "{" record_update ("," record_update)* "}"
  private static boolean record_update_or_lable_1_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_update_or_lable_1_0_0(builder_, level_ + 1);
    if (!result_) result_ = record_update_or_lable_1_0_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // (":" | "=") expr
  private static boolean record_update_or_lable_1_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = record_update_or_lable_1_0_0_0(builder_, level_ + 1);
    result_ = result_ && expr(builder_, level_ + 1);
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

  // "{" record_update ("," record_update)* "}"
  private static boolean record_update_or_lable_1_0_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_BRACE);
    result_ = result_ && record_update(builder_, level_ + 1);
    result_ = result_ && record_update_or_lable_1_0_1_2(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_BRACE);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // ("," record_update)*
  private static boolean record_update_or_lable_1_0_1_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_1_2")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!record_update_or_lable_1_0_1_2_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "record_update_or_lable_1_0_1_2", pos_)) break;
    }
    return true;
  }

  // "," record_update
  private static boolean record_update_or_lable_1_0_1_2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "record_update_or_lable_1_0_1_2_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_COMMA);
    result_ = result_ && record_update(builder_, level_ + 1);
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
  // LIT_RAW_STRING | LIT_STRING
  static boolean string(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "string")) return false;
    if (!nextTokenIs(builder_, "", LIT_RAW_STRING, LIT_STRING)) return false;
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
  // (type4 qual_op)* type4 [("->" |  "=>") type1]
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

  // (type4 qual_op)*
  private static boolean type2_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type2_0")) return false;
    while (true) {
      int pos_ = current_position_(builder_);
      if (!type2_0_0(builder_, level_ + 1)) break;
      if (!empty_element_parsed_guard_(builder_, "type2_0", pos_)) break;
    }
    return true;
  }

  // type4 qual_op
  private static boolean type2_0_0(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type2_0_0")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = type4(builder_, level_ + 1);
    result_ = result_ && qual_op(builder_, level_ + 1);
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
  // "_"
  //   | ident
  //   | qual_proper_name
  //   | qual_symbol
  //   | string
  //   | int
  //   | hole
  //   | "(->)"
  //   | "{" [row] "}"
  //   | "(" [row | type1 | type_kinded_atom type_hint] ")"
  static boolean type_atom(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_atom")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_UNDERSCORE);
    if (!result_) result_ = ident(builder_, level_ + 1);
    if (!result_) result_ = qual_proper_name(builder_, level_ + 1);
    if (!result_) result_ = qual_symbol(builder_, level_ + 1);
    if (!result_) result_ = string(builder_, level_ + 1);
    if (!result_) result_ = int_$(builder_, level_ + 1);
    if (!result_) result_ = hole(builder_, level_ + 1);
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
  static boolean type_hint(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_hint")) return false;
    if (!nextTokenIs(builder_, TOKEN_DOUBLE_COLON)) return false;
    boolean result_, pinned_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_);
    result_ = consumeToken(builder_, TOKEN_DOUBLE_COLON);
    pinned_ = result_; // pin = 1
    result_ = result_ && type(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, pinned_, null);
    return result_ || pinned_;
  }

  /* ********************************************************** */
  // '_'
  //     | qual_proper_name
  //     | qual_symbol
  //     | int
  //     | hole
  //     | '{' row '}'
  //     | '(' row ')'
  //     | '(' type1 ')'
  //     | '(' type_kinded_atom '::' type ')'
  static boolean type_kinded_atom(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_UNDERSCORE);
    if (!result_) result_ = qual_proper_name(builder_, level_ + 1);
    if (!result_) result_ = qual_symbol(builder_, level_ + 1);
    if (!result_) result_ = int_$(builder_, level_ + 1);
    if (!result_) result_ = hole(builder_, level_ + 1);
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

  // '(' type_kinded_atom '::' type ')'
  private static boolean type_kinded_atom_8(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_kinded_atom_8")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && type_kinded_atom(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_DOUBLE_COLON);
    result_ = result_ && type(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // ident
  //     | '@' ident
  //     | '(' ident '::' type ')'
  //     | '(' '@' ident '::' type ')'
  static boolean type_var_binding(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ident(builder_, level_ + 1);
    if (!result_) result_ = type_var_binding_1(builder_, level_ + 1);
    if (!result_) result_ = type_var_binding_2(builder_, level_ + 1);
    if (!result_) result_ = type_var_binding_3(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '@' ident
  private static boolean type_var_binding_1(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_1")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_OPERATOR_AT);
    result_ = result_ && ident(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' ident '::' type ')'
  private static boolean type_var_binding_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LEFT_PAREN);
    result_ = result_ && ident(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_DOUBLE_COLON);
    result_ = result_ && type(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // '(' '@' ident '::' type ')'
  private static boolean type_var_binding_3(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_3")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeTokens(builder_, 0, TOKEN_LEFT_PAREN, TOKEN_OPERATOR_AT);
    result_ = result_ && ident(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_DOUBLE_COLON);
    result_ = result_ && type(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_RIGHT_PAREN);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  /* ********************************************************** */
  // ident | "(" value_signature")"
  static boolean type_var_binding_plain(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "type_var_binding_plain")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = ident(builder_, level_ + 1);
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
  // ident binder_atom* guarded_decl
  public static boolean value_declaration(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_declaration")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VALUE_DECLARATION, "<value declaration>");
    result_ = ident(builder_, level_ + 1);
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
  // ident type_hint
  public static boolean value_signature(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "value_signature")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, VALUE_SIGNATURE, "<value signature>");
    result_ = ident(builder_, level_ + 1);
    result_ = result_ && type_hint(builder_, level_ + 1);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

}
