// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface Constraint extends PsiElement {

  @Nullable
  Constraint getConstraint();

  @Nullable
  QualifiedProperName getQualifiedProperName();

  @NotNull
  List<Type> getTypeList();

}
