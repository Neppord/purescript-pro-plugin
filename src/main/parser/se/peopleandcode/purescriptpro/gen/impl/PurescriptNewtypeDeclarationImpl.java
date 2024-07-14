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
  @Nullable
  public PurescriptHoleType getHoleType() {
    return findChildByClass(PurescriptHoleType.class);
  }

  @Override
  @NotNull
  public List<PurescriptIdentifier> getIdentifierList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptIdentifier.class);
  }

  @Override
  @NotNull
  public List<PurescriptProperName> getProperNameList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptProperName.class);
  }

  @Override
  @NotNull
  public List<PurescriptQualifiedOperator> getQualifiedOperatorList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptQualifiedOperator.class);
  }

  @Override
  @Nullable
  public PurescriptQualifiedProperName getQualifiedProperName() {
    return findChildByClass(PurescriptQualifiedProperName.class);
  }

  @Override
  @Nullable
  public PurescriptQualifiedSymbol getQualifiedSymbol() {
    return findChildByClass(PurescriptQualifiedSymbol.class);
  }

  @Override
  @NotNull
  public List<PurescriptTypeHint> getTypeHintList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptTypeHint.class);
  }

  @Override
  @NotNull
  public List<PurescriptValueSignature> getValueSignatureList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptValueSignature.class);
  }

  @Override
  @Nullable
  public PurescriptWildcard getWildcard() {
    return findChildByClass(PurescriptWildcard.class);
  }

  @Override
  @Nullable
  public PsiElement getInt() {
    return findChildByType(INT);
  }

  @Override
  @Nullable
  public PsiElement getRawString() {
    return findChildByType(RAW_STRING);
  }

  @Override
  @Nullable
  public PsiElement getString() {
    return findChildByType(STRING);
  }

}
