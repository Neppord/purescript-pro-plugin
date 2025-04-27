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

public class PurescriptConstraintImpl extends ASTWrapperPsiElement implements PurescriptConstraint {

  public PurescriptConstraintImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitConstraint(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public PurescriptConstraint getConstraint() {
    return PsiTreeUtil.getChildOfType(this, PurescriptConstraint.class);
  }

  @Override
  @Nullable
  public PurescriptQualifiedProperName getQualifiedProperName() {
    return PsiTreeUtil.getChildOfType(this, PurescriptQualifiedProperName.class);
  }

  @Override
  @NotNull
  public List<PurescriptType> getTypeList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptType.class);
  }

}
