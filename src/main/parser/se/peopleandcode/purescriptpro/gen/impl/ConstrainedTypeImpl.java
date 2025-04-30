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

public class ConstrainedTypeImpl extends TypeImpl implements ConstrainedType {

  public ConstrainedTypeImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull Visitor visitor) {
    visitor.visitConstrainedType(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<Type> getTypeList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, Type.class);
  }

  @Override
  @NotNull
  public PsiElement getRightFatArrow() {
    return notNullChild(findChildByType(RIGHT_FAT_ARROW));
  }

}
