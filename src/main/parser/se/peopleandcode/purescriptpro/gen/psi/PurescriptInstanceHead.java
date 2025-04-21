// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptInstanceHead extends PsiElement {

  @Nullable
  PurescriptConstraints getConstraints();

  @Nullable
  PurescriptIdentifier getIdentifier();

  @Nullable
  PurescriptInstanceArguments getInstanceArguments();

  @Nullable
  PurescriptInstanceName getInstanceName();

  @Nullable
  PsiElement getDoubleColon();

  @Nullable
  PsiElement getRightFatArrow();

}
