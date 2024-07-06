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

public class PurescriptBinderStatementImpl extends ASTWrapperPsiElement implements PurescriptBinderStatement {

  public PurescriptBinderStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitBinderStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public PurescriptBinder getBinder() {
    return findNotNullChildByClass(PurescriptBinder.class);
  }

  @Override
  @NotNull
  public PurescriptExpression getExpression() {
    return findNotNullChildByClass(PurescriptExpression.class);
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
  public List<PurescriptInt> getIntList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptInt.class);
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
  public List<PurescriptWildcard> getWildcardList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptWildcard.class);
  }

}
