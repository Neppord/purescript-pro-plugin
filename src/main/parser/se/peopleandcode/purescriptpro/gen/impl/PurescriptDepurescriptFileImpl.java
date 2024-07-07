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

public class PurescriptDepurescriptFileImpl extends ASTWrapperPsiElement implements PurescriptDepurescriptFile {

  public PurescriptDepurescriptFileImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitDepurescriptFile(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public PurescriptDeclarations getDeclarations() {
    return findNotNullChildByClass(PurescriptDeclarations.class);
  }

  @Override
  @Nullable
  public PurescriptExports getExports() {
    return findChildByClass(PurescriptExports.class);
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

}
