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
  // ident
  //   | symbol
  //   | proper_name data_members?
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

  // proper_name data_members?
  private static boolean export_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "export_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && export_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // data_members?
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
  // ("(" export ("," export)* ")")?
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
  //      | proper_name data_members?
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

  // proper_name data_members?
  private static boolean import_2(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "import_2")) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = proper_name(builder_, level_ + 1);
    result_ = result_ && import_2_1(builder_, level_ + 1);
    exit_section_(builder_, marker_, null, result_);
    return result_;
  }

  // data_members?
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
  // "import" module_name "hiding"? ("(" import ("," import)* ")")* ("as" module_name)?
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

  // "hiding"?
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
  // module_header
  static boolean purescript_file(PsiBuilder builder_, int level_) {
    return module_header(builder_, level_ + 1);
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

}
