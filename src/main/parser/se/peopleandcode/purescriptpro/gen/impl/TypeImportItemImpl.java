// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.imports.TypeImportItemMixin;
import se.peopleandcode.purescriptpro.gen.psi.*;
import com.intellij.psi.stubs.IStubElementType;
import se.peopleandcode.purescriptpro.imports.TypeImportItemMixin.Stub;

public class TypeImportItemImpl extends TypeImportItemMixin implements TypeImportItem {

  public TypeImportItemImpl(ASTNode node) {
    super(node);
  }

  public TypeImportItemImpl(Stub stub, IStubElementType stubType) {
    super(stub, stubType);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitTypeImportItem(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public Constructors getConstructors() {
    return PsiTreeUtil.getChildOfType(this, Constructors.class);
  }

  @Override
  @NotNull
  public ProperName getProperName() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, ProperName.class));
  }

}
