// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import com.intellij.extapi.psi.ASTWrapperPsiElement;
import se.peopleandcode.purescriptpro.gen.psi.*;

public class PurescriptExportImpl extends ASTWrapperPsiElement implements PurescriptExport {

  public PurescriptExportImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitExport(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public PurescriptDataMembers getDataMembers() {
    return findChildByClass(PurescriptDataMembers.class);
  }

  @Override
  @Nullable
  public PurescriptIdentifier getIdentifier() {
    return findChildByClass(PurescriptIdentifier.class);
  }

  @Override
  @Nullable
  public PurescriptModuleName getModuleName() {
    return findChildByClass(PurescriptModuleName.class);
  }

  @Override
  @Nullable
  public PurescriptProperName getProperName() {
    return findChildByClass(PurescriptProperName.class);
  }

  @Override
  @Nullable
  public PsiElement getSymbol() {
    return findChildByType(SYMBOL);
  }

}
