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

public class ConstraintImpl extends ASTWrapperPsiElement implements Constraint {

  public ConstraintImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitConstraint(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public Constraint getConstraint() {
    return PsiTreeUtil.getChildOfType(this, Constraint.class);
  }

  @Override
  @Nullable
  public QualifiedProperName getQualifiedProperName() {
    return PsiTreeUtil.getChildOfType(this, QualifiedProperName.class);
  }

  @Override
  @NotNull
  public List<Type> getTypeList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, Type.class);
  }

}
