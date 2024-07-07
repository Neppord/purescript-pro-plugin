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
  public List<PurescriptHoleExpression> getHoleExpressionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptHoleExpression.class);
  }

  @Override
  @NotNull
  public List<PurescriptIdentifier> getIdentifierList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptIdentifier.class);
  }

  @Override
  @NotNull
  public List<PurescriptInt> getIntList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptInt.class);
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
  @NotNull
  public List<PurescriptQualifiedProperName> getQualifiedProperNameList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptQualifiedProperName.class);
  }

  @Override
  @NotNull
  public List<PurescriptQualifiedSymbol> getQualifiedSymbolList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptQualifiedSymbol.class);
  }

  @Override
  @NotNull
  public List<PurescriptString> getStringList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptString.class);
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
  @NotNull
  public List<PurescriptWildcard> getWildcardList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptWildcard.class);
  }

}
