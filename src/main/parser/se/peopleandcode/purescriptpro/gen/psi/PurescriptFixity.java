// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptFixity extends PsiElement {

  @NotNull
  PurescriptExpression getExpression();

  @NotNull
  PurescriptOp getOp();

  @Nullable
  PsiElement getInt();

  @Nullable
  PsiElement getNumber();

}
