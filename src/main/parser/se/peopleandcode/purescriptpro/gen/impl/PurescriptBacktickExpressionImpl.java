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

public class PurescriptBacktickExpressionImpl extends PurescriptExpressionImpl implements PurescriptBacktickExpression {

  public PurescriptBacktickExpressionImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitBacktickExpression(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public PurescriptBacktickOperator getBacktickOperator() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, PurescriptBacktickOperator.class));
  }

  @Override
  @NotNull
  public List<PurescriptExpression> getExpressionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptExpression.class);
  }

}
