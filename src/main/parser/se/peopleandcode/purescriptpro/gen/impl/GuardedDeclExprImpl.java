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

public class GuardedDeclExprImpl extends ASTWrapperPsiElement implements GuardedDeclExpr {

  public GuardedDeclExprImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitGuardedDeclExpr(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public Expression getExpression() {
    return PsiTreeUtil.getChildOfType(this, Expression.class);
  }

  @Override
  @NotNull
  public Guard getGuard() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, Guard.class));
  }

  @Override
  @Nullable
  public WhereBody getWhereBody() {
    return PsiTreeUtil.getChildOfType(this, WhereBody.class);
  }

}
