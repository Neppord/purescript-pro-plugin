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

public class PurescriptImportDeclImpl extends ASTWrapperPsiElement implements PurescriptImportDecl {

  public PurescriptImportDeclImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitImportDecl(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<PurescriptImportItem> getImportItemList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptImportItem.class);
  }

  @Override
  @NotNull
  public List<PurescriptModuleName> getModuleNameList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptModuleName.class);
  }

}
