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

public class PurescriptInstanceHeadImpl extends ASTWrapperPsiElement implements PurescriptInstanceHead {

  public PurescriptInstanceHeadImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitInstanceHead(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public PurescriptConstraints getConstraints() {
    return PsiTreeUtil.getChildOfType(this, PurescriptConstraints.class);
  }

  @Override
  @Nullable
  public PurescriptIdentifier getIdentifier() {
    return PsiTreeUtil.getChildOfType(this, PurescriptIdentifier.class);
  }

  @Override
  @Nullable
  public PurescriptInstanceArguments getInstanceArguments() {
    return PsiTreeUtil.getChildOfType(this, PurescriptInstanceArguments.class);
  }

  @Override
  @Nullable
  public PurescriptInstanceName getInstanceName() {
    return PsiTreeUtil.getChildOfType(this, PurescriptInstanceName.class);
  }

  @Override
  @Nullable
  public PsiElement getDoubleColon() {
    return findChildByType(DOUBLE_COLON);
  }

  @Override
  @Nullable
  public PsiElement getRightFatArrow() {
    return findChildByType(RIGHT_FAT_ARROW);
  }

}
