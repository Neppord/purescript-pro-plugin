// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface BinderStatement extends Statement {

  @NotNull
  Binder getBinder();

  @Nullable
  Expression getExpression();

  @Nullable
  TypeHint getTypeHint();

  @NotNull
  PsiElement getLeftArrow();

}
