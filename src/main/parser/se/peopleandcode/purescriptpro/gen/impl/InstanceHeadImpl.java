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

public class InstanceHeadImpl extends ASTWrapperPsiElement implements InstanceHead {

  public InstanceHeadImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitInstanceHead(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public Constraints getConstraints() {
    return PsiTreeUtil.getChildOfType(this, Constraints.class);
  }

  @Override
  @Nullable
  public Identifier getIdentifier() {
    return PsiTreeUtil.getChildOfType(this, Identifier.class);
  }

  @Override
  @Nullable
  public InstanceArguments getInstanceArguments() {
    return PsiTreeUtil.getChildOfType(this, InstanceArguments.class);
  }

  @Override
  @Nullable
  public InstanceName getInstanceName() {
    return PsiTreeUtil.getChildOfType(this, InstanceName.class);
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
