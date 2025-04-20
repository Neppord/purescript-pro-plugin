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

public class PurescriptClassSignatureImpl extends ASTWrapperPsiElement implements PurescriptClassSignature {

  public PurescriptClassSignatureImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitClassSignature(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public PurescriptProperName getProperName() {
    return findNotNullChildByClass(PurescriptProperName.class);
  }

  @Override
  @NotNull
  public PurescriptType getType() {
    return findNotNullChildByClass(PurescriptType.class);
  }

  @Override
  @NotNull
  public PsiElement getDoubleColon() {
    return findNotNullChildByType(DOUBLE_COLON);
  }

}
