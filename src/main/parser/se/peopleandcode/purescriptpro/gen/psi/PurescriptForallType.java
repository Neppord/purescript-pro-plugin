// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptForallType extends PurescriptType {

  @NotNull
  List<PurescriptIdentifier> getIdentifierList();

  @Nullable
  PurescriptType getType();

  @NotNull
  List<PurescriptTypeHint> getTypeHintList();

}
