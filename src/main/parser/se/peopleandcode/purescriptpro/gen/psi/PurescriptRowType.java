// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptRowType extends PurescriptType {

  @Nullable
  PurescriptQualifiedProperName getQualifiedProperName();

  @Nullable
  PurescriptQualifiedSymbol getQualifiedSymbol();

  @Nullable
  PurescriptType getType();

  @NotNull
  List<PurescriptTypeHint> getTypeHintList();

  @Nullable
  PsiElement getInt();

}
