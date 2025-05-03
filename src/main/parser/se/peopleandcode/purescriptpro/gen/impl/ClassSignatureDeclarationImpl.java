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

public class ClassSignatureDeclarationImpl extends ASTWrapperPsiElement implements ClassSignatureDeclaration {

  public ClassSignatureDeclarationImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitClassSignatureDeclaration(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public ProperName getProperName() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, ProperName.class));
  }

  @Override
  @NotNull
  public Type getType() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, Type.class));
  }

  @Override
  @NotNull
  public PsiElement getDoubleColon() {
    return notNullChild(findChildByType(DOUBLE_COLON));
  }

}
