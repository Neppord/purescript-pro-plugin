// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.gen.psi.*;

public class PurescriptBinderStatementImpl extends PurescriptStatementImpl implements PurescriptBinderStatement {

  public PurescriptBinderStatementImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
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
  @Nullable
  public PurescriptExpression getExpression() {
    return findChildByClass(PurescriptExpression.class);
  }

  @Override
  @Nullable
  public PurescriptType getType() {
    return findChildByClass(PurescriptType.class);
  }

  @Override
  @Nullable
  public PsiElement getDoubleColon() {
    return findChildByType(DOUBLE_COLON);
  }

  @Override
  @NotNull
  public PsiElement getLeftArrow() {
    return findNotNullChildByType(LEFT_ARROW);
  }

}
