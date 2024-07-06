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

public class PurescriptExpressionImpl extends ASTWrapperPsiElement implements PurescriptExpression {

  public PurescriptExpressionImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitExpression(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<PurescriptArrayBinder> getArrayBinderList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptArrayBinder.class);
  }

  @Override
  @NotNull
  public List<PurescriptBinder> getBinderList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptBinder.class);
  }

  @Override
  @NotNull
  public List<PurescriptBoolean> getBooleanList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptBoolean.class);
  }

  @Override
  @NotNull
  public List<PurescriptCaseExpression> getCaseExpressionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptCaseExpression.class);
  }

  @Override
  @NotNull
  public List<PurescriptChar> getCharList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptChar.class);
  }

  @Override
  @NotNull
  public List<PurescriptDoBlock> getDoBlockList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptDoBlock.class);
  }

  @Override
  @NotNull
  public List<PurescriptDoStatements> getDoStatementsList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptDoStatements.class);
  }

  @Override
  @NotNull
  public List<PurescriptExpression> getExpressionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptExpression.class);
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
  public List<PurescriptIfExpression> getIfExpressionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptIfExpression.class);
  }

  @Override
  @NotNull
  public List<PurescriptInt> getIntList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptInt.class);
  }

  @Override
  @NotNull
  public List<PurescriptNumber> getNumberList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptNumber.class);
  }

  @Override
  @NotNull
  public List<PurescriptQualifiedIdentifier> getQualifiedIdentifierList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptQualifiedIdentifier.class);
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
  public List<PurescriptRecordBinder> getRecordBinderList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptRecordBinder.class);
  }

  @Override
  @NotNull
  public List<PurescriptString> getStringList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptString.class);
  }

  @Override
  @NotNull
  public List<PurescriptValueDeclaration> getValueDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptValueDeclaration.class);
  }

  @Override
  @NotNull
  public List<PurescriptValueSignature> getValueSignatureList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptValueSignature.class);
  }

  @Override
  @NotNull
  public List<PurescriptWhereBody> getWhereBodyList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptWhereBody.class);
  }

  @Override
  @NotNull
  public List<PurescriptWildcard> getWildcardList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptWildcard.class);
  }

}
