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

public class PurescriptModuleHeaderImpl extends ASTWrapperPsiElement implements PurescriptModuleHeader {

  public PurescriptModuleHeaderImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitModuleHeader(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<PurescriptExport> getExportList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptExport.class);
  }

  @Override
  @NotNull
  public PurescriptImports getImports() {
    return findNotNullChildByClass(PurescriptImports.class);
  }

  @Override
  @NotNull
  public PurescriptModuleName getModuleName() {
    return findNotNullChildByClass(PurescriptModuleName.class);
  }

  @Override
  @Nullable
  public PsiElement getEnd() {
    return findChildByType(END);
  }

}
