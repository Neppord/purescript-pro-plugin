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

public class PurescriptGuardedDeclImpl extends ASTWrapperPsiElement implements PurescriptGuardedDecl {

  public PurescriptGuardedDeclImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitGuardedDecl(this);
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
  @NotNull
  public List<PurescriptGuardedDeclExpr> getGuardedDeclExprList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptGuardedDeclExpr.class);
  }

  @Override
  @Nullable
  public PurescriptWhereBody getWhereBody() {
    return PsiTreeUtil.getChildOfType(this, PurescriptWhereBody.class);
  }

}
