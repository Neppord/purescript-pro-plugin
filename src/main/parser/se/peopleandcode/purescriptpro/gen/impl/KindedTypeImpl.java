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

public class KindedTypeImpl extends TypeImpl implements KindedType {

  public KindedTypeImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull Visitor visitor) {
    visitor.visitKindedType(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public QualifiedProperName getQualifiedProperName() {
    return PsiTreeUtil.getChildOfType(this, QualifiedProperName.class);
  }

  @Override
  @Nullable
  public QualifiedSymbol getQualifiedSymbol() {
    return PsiTreeUtil.getChildOfType(this, QualifiedSymbol.class);
  }

  @Override
  @Nullable
  public Type getType() {
    return PsiTreeUtil.getChildOfType(this, Type.class);
  }

  @Override
  @NotNull
  public List<TypeHint> getTypeHintList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, TypeHint.class);
  }

  @Override
  @Nullable
  public PsiElement getInt() {
    return findChildByType(INT);
  }

}
