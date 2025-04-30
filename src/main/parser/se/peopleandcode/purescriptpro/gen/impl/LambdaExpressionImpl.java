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

public class LambdaExpressionImpl extends ExpressionImpl implements LambdaExpression {

  public LambdaExpressionImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull Visitor visitor) {
    visitor.visitLambdaExpression(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<ArrayBinder> getArrayBinderList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ArrayBinder.class);
  }

  @Override
  @NotNull
  public List<Binder> getBinderList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, Binder.class);
  }

  @Override
  @Nullable
  public Expression getExpression() {
    return PsiTreeUtil.getChildOfType(this, Expression.class);
  }

  @Override
  @NotNull
  public List<Identifier> getIdentifierList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, Identifier.class);
  }

  @Override
  @NotNull
  public List<QualifiedProperName> getQualifiedProperNameList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, QualifiedProperName.class);
  }

  @Override
  @NotNull
  public List<RecordBinder> getRecordBinderList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, RecordBinder.class);
  }

  @Override
  @NotNull
  public List<TypeHint> getTypeHintList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, TypeHint.class);
  }

  @Override
  @NotNull
  public List<Wildcard> getWildcardList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, Wildcard.class);
  }

  @Override
  @NotNull
  public PsiElement getRightArrow() {
    return notNullChild(findChildByType(RIGHT_ARROW));
  }

}
