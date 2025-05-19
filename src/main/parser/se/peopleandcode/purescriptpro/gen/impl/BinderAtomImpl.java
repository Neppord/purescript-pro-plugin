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

public class BinderAtomImpl extends ASTWrapperPsiElement implements BinderAtom {

  public BinderAtomImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitBinderAtom(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public ArrayBinder getArrayBinder() {
    return PsiTreeUtil.getChildOfType(this, ArrayBinder.class);
  }

  @Override
  @Nullable
  public Binder getBinder() {
    return PsiTreeUtil.getChildOfType(this, Binder.class);
  }

  @Override
  @Nullable
  public NamedBinder getNamedBinder() {
    return PsiTreeUtil.getChildOfType(this, NamedBinder.class);
  }

  @Override
  @Nullable
  public QualifiedProperName getQualifiedProperName() {
    return PsiTreeUtil.getChildOfType(this, QualifiedProperName.class);
  }

  @Override
  @Nullable
  public RecordBinder getRecordBinder() {
    return PsiTreeUtil.getChildOfType(this, RecordBinder.class);
  }

  @Override
  @Nullable
  public TypeHint getTypeHint() {
    return PsiTreeUtil.getChildOfType(this, TypeHint.class);
  }

  @Override
  @Nullable
  public Wildcard getWildcard() {
    return PsiTreeUtil.getChildOfType(this, Wildcard.class);
  }

  @Override
  @Nullable
  public PsiElement getChar() {
    return findChildByType(CHAR);
  }

  @Override
  @Nullable
  public PsiElement getInt() {
    return findChildByType(INT);
  }

  @Override
  @Nullable
  public PsiElement getNumber() {
    return findChildByType(NUMBER);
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
