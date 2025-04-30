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

public class ImportDeclImpl extends ASTWrapperPsiElement implements ImportDecl {

  public ImportDeclImpl(@NotNull ASTNode node) {
    super(node);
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
  @Nullable
  public ImportItemList getImportItemList() {
    return PsiTreeUtil.getChildOfType(this, ImportItemList.class);
  }

  @Override
  @Nullable
  public ModuleAlias getModuleAlias() {
    return PsiTreeUtil.getChildOfType(this, ModuleAlias.class);
  }

  @Override
  @NotNull
  public ModuleReference getModuleReference() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, ModuleReference.class));
  }

}
