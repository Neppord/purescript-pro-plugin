// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.imports.ClassImportItemMixin;
import se.peopleandcode.purescriptpro.gen.psi.*;
import com.intellij.psi.stubs.IStubElementType;
import se.peopleandcode.purescriptpro.imports.ClassImportItemMixin.Stub;

public class ClassImportItemImpl extends ClassImportItemMixin implements ClassImportItem {

  public ClassImportItemImpl(ASTNode node) {
    super(node);
  }

  public ClassImportItemImpl(Stub stub, IStubElementType stubType) {
    super(stub, stubType);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitClassImportItem(this);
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

}
