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
  // "module" module_name "where"
  public static boolean module_header(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_header")) return false;
    if (!nextTokenIs(builder_, TOKEN_LOWER_MODULE)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_);
    result_ = consumeToken(builder_, TOKEN_LOWER_MODULE);
    result_ = result_ && module_name(builder_, level_ + 1);
    result_ = result_ && consumeToken(builder_, TOKEN_LOWER_WHERE);
    exit_section_(builder_, marker_, MODULE_HEADER, result_);
    return result_;
  }

  /* ********************************************************** */
  // UPPER | QUAL_UPPER
  public static boolean module_name(PsiBuilder builder_, int level_) {
    if (!recursion_guard_(builder_, level_, "module_name")) return false;
    if (!nextTokenIs(builder_, "<module name>", QUAL_UPPER, UPPER)) return false;
    boolean result_;
    Marker marker_ = enter_section_(builder_, level_, _NONE_, MODULE_NAME, "<module name>");
    result_ = consumeToken(builder_, UPPER);
    if (!result_) result_ = consumeToken(builder_, QUAL_UPPER);
    exit_section_(builder_, level_, marker_, result_, false, null);
    return result_;
  }

  /* ********************************************************** */
  // module_header
  static boolean purescript_file(PsiBuilder builder_, int level_) {
    return module_header(builder_, level_ + 1);
  }

}
