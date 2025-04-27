// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.gen.psi.*;

public class PurescriptQualifiedProperNameExpressionImpl extends PurescriptExpressionImpl implements PurescriptQualifiedProperNameExpression {

  public PurescriptQualifiedProperNameExpressionImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitQualifiedProperNameExpression(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public PurescriptQualifiedProperName getQualifiedProperName() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, PurescriptQualifiedProperName.class));
  }

}
