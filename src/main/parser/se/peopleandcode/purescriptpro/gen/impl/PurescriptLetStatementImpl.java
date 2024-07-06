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

public class PurescriptLetStatementImpl extends ASTWrapperPsiElement implements PurescriptLetStatement {

  public PurescriptLetStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitLetStatement(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<PurescriptBinder> getBinderList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptBinder.class);
  }

  @Override
  @NotNull
  public List<PurescriptExpression> getExpressionList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptExpression.class);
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

}
