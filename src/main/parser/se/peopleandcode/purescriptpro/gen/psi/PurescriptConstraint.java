// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptConstraint extends PsiElement {

  @Nullable
  PurescriptConstraint getConstraint();

  @Nullable
  PurescriptQualifiedProperName getQualifiedProperName();

  @NotNull
  List<PurescriptType> getTypeList();

}
