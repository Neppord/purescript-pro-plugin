// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.imports.ImportMixin;
import se.peopleandcode.purescriptpro.gen.psi.*;
import com.intellij.psi.stubs.IStubElementType;
import se.peopleandcode.purescriptpro.imports.ImportMixin.Stub;

public class ImportDeclImpl extends ImportMixin implements ImportDecl {

  public ImportDeclImpl(ASTNode node) {
    super(node);
  }

  public ImportDeclImpl(Stub stub, IStubElementType stubType) {
    super(stub, stubType);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitImportDecl(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<ClassImportItem> getClassImportItemList() {
    return PsiTreeUtil.getStubChildrenOfTypeAsList(this, ClassImportItem.class);
  }

  @Override
  @NotNull
  public List<KindImportItem> getKindImportItemList() {
    return PsiTreeUtil.getStubChildrenOfTypeAsList(this, KindImportItem.class);
  }

  @Override
  @Nullable
  public ModuleAlias getModuleAlias() {
    return PsiTreeUtil.getChildOfType(this, ModuleAlias.class);
  }

  @Override
  @NotNull
  public ModuleReference getModuleReference() {
    return notNullChild(PsiTreeUtil.getStubChildOfType(this, ModuleReference.class));
  }

  @Override
  @NotNull
  public List<SymbolImportItem> getSymbolImportItemList() {
    return PsiTreeUtil.getStubChildrenOfTypeAsList(this, SymbolImportItem.class);
  }

  @Override
  @NotNull
  public List<TypeImportItem> getTypeImportItemList() {
    return PsiTreeUtil.getStubChildrenOfTypeAsList(this, TypeImportItem.class);
  }

  @Override
  @NotNull
  public List<TypeSymbolImportItem> getTypeSymbolImportItemList() {
    return PsiTreeUtil.getStubChildrenOfTypeAsList(this, TypeSymbolImportItem.class);
  }

  @Override
  @NotNull
  public List<ValueImportItem> getValueImportItemList() {
    return PsiTreeUtil.getStubChildrenOfTypeAsList(this, ValueImportItem.class);
  }

}
