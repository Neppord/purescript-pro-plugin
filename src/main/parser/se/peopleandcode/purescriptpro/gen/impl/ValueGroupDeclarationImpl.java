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

public class ValueGroupDeclarationImpl extends ASTWrapperPsiElement implements ValueGroupDeclaration {

  public ValueGroupDeclarationImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitValueGroupDeclaration(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<ValueDeclaration> getValueDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ValueDeclaration.class);
  }

  @Override
  @NotNull
  public List<ValueSignatureDeclaration> getValueSignatureDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ValueSignatureDeclaration.class);
  }

}
