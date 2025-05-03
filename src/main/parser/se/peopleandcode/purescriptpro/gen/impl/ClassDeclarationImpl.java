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

public class ClassDeclarationImpl extends ASTWrapperPsiElement implements ClassDeclaration {

  public ClassDeclarationImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitClassDeclaration(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<Constraints> getConstraintsList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, Constraints.class);
  }

  @Override
  @NotNull
  public List<Identifier> getIdentifierList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, Identifier.class);
  }

  @Override
  @NotNull
  public ProperName getProperName() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, ProperName.class));
  }

  @Override
  @NotNull
  public List<ValueSignature> getValueSignatureList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ValueSignature.class);
  }

}
