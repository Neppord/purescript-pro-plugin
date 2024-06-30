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

public class PurescriptNewtypeDeclarationImpl extends ASTWrapperPsiElement implements PurescriptNewtypeDeclaration {

  public PurescriptNewtypeDeclarationImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitNewtypeDeclaration(this);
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
  @Nullable
  public PurescriptQualProperName getQualProperName() {
    return findChildByClass(PurescriptQualProperName.class);
  }

  @Override
  @Nullable
  public PurescriptQualSymbol getQualSymbol() {
    return findChildByClass(PurescriptQualSymbol.class);
  }

  @Override
  @NotNull
  public List<PurescriptValueSignature> getValueSignatureList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptValueSignature.class);
  }

  @Override
  @Nullable
  public PsiElement getLitInt() {
    return findChildByType(LIT_INT);
  }

  @Override
  @Nullable
  public PsiElement getLitRawString() {
    return findChildByType(LIT_RAW_STRING);
  }

  @Override
  @Nullable
  public PsiElement getLitString() {
    return findChildByType(LIT_STRING);
  }

}
