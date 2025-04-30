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

public class NakedBinderLetBindingImpl extends LetBindingImpl implements NakedBinderLetBinding {

  public NakedBinderLetBindingImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull Visitor visitor) {
    visitor.visitNakedBinderLetBinding(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public Binder getBinder() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, Binder.class));
  }

  @Override
  @Nullable
  public Expression getExpression() {
    return PsiTreeUtil.getChildOfType(this, Expression.class);
  }

  @Override
  @Nullable
  public WhereBody getWhereBody() {
    return PsiTreeUtil.getChildOfType(this, WhereBody.class);
  }

}
