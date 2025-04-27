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

public class PurescriptLetExpressionImpl extends PurescriptExpressionImpl implements PurescriptLetExpression {

  public PurescriptLetExpressionImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitLetExpression(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public PurescriptExpression getExpression() {
    return PsiTreeUtil.getChildOfType(this, PurescriptExpression.class);
  }

  @Override
  @Nullable
  public PurescriptLetBlock getLetBlock() {
    return PsiTreeUtil.getChildOfType(this, PurescriptLetBlock.class);
  }

}
