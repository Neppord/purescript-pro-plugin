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

public class PurescriptTypeDeclarationImpl extends ASTWrapperPsiElement implements PurescriptTypeDeclaration {

  public PurescriptTypeDeclarationImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitTypeDeclaration(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<PurescriptIdent> getIdentList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptIdent.class);
  }

  @Override
  @NotNull
  public List<PurescriptProperName> getProperNameList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptProperName.class);
  }

  @Override
  @NotNull
  public List<PurescriptQualOp> getQualOpList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptQualOp.class);
  }

  @Override
  @NotNull
  public List<PurescriptQualProperName> getQualProperNameList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptQualProperName.class);
  }

  @Override
  @NotNull
  public List<PurescriptQualSymbol> getQualSymbolList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptQualSymbol.class);
  }

  @Override
  @NotNull
  public List<PurescriptValueSignature> getValueSignatureList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptValueSignature.class);
  }

}
