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

public class PurescriptDeclarationsImpl extends ASTWrapperPsiElement implements PurescriptDeclarations {

  public PurescriptDeclarationsImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitDeclarations(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<PurescriptClassDeclaration> getClassDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptClassDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptDataDeclaration> getDataDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptDataDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptDeriveDeclaration> getDeriveDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptDeriveDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptDeriveNewTypeDeclaration> getDeriveNewTypeDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptDeriveNewTypeDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptForeignImportDataDeclaration> getForeignImportDataDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptForeignImportDataDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptForeignImportDeclaration> getForeignImportDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptForeignImportDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptHole> getHoleList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptHole.class);
  }

  @Override
  @NotNull
  public List<PurescriptIdentifier> getIdentifierList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptIdentifier.class);
  }

  @Override
  @NotNull
  public List<PurescriptInstanceDeclaration> getInstanceDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptInstanceDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptInt> getIntList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptInt.class);
  }

  @Override
  @NotNull
  public List<PurescriptNewtypeDeclaration> getNewtypeDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptNewtypeDeclaration.class);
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
  public List<PurescriptTypeDeclaration> getTypeDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptTypeDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptValueDeclaration> getValueDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptValueDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptValueSignatureDeclaration> getValueSignatureDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptValueSignatureDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptWildcard> getWildcardList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptWildcard.class);
  }

}
