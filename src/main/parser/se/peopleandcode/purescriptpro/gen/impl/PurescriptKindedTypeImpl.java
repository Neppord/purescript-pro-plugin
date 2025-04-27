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

public class PurescriptKindedTypeImpl extends PurescriptTypeImpl implements PurescriptKindedType {

  public PurescriptKindedTypeImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitKindedType(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public PurescriptQualifiedProperName getQualifiedProperName() {
    return PsiTreeUtil.getChildOfType(this, PurescriptQualifiedProperName.class);
  }

  @Override
  @Nullable
  public PurescriptQualifiedSymbol getQualifiedSymbol() {
    return PsiTreeUtil.getChildOfType(this, PurescriptQualifiedSymbol.class);
  }

  @Override
  @Nullable
  public PurescriptType getType() {
    return PsiTreeUtil.getChildOfType(this, PurescriptType.class);
  }

  @Override
  @NotNull
  public List<PurescriptTypeHint> getTypeHintList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptTypeHint.class);
  }

  @Override
  @Nullable
  public PsiElement getInt() {
    return findChildByType(INT);
  }

}
