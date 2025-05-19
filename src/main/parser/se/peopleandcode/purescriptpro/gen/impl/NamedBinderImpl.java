// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.value.NamedBinderMixin;
import se.peopleandcode.purescriptpro.gen.psi.*;

public class NamedBinderImpl extends NamedBinderMixin implements NamedBinder {

  public NamedBinderImpl(ASTNode node) {
    super(node);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitNamedBinder(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public BinderAtom getBinderAtom() {
    return PsiTreeUtil.getChildOfType(this, BinderAtom.class);
  }

  @Override
  @NotNull
  public Identifier getIdentifier() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, Identifier.class));
  }

}
