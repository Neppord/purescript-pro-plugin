// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.value.ValueGroupDeclarationMixin;
import se.peopleandcode.purescriptpro.gen.psi.*;
import com.intellij.psi.stubs.IStubElementType;
import se.peopleandcode.purescriptpro.value.ValueGroupDeclarationMixin.Stub;

public class ValueGroupDeclarationImpl extends ValueGroupDeclarationMixin implements ValueGroupDeclaration {

  public ValueGroupDeclarationImpl(ASTNode node) {
    super(node);
  }

  public ValueGroupDeclarationImpl(Stub stub, IStubElementType stubType) {
    super(stub, stubType);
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
