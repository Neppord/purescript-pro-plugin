// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface InstanceHead extends PsiElement {

  @Nullable
  Constraints getConstraints();

  @Nullable
  Identifier getIdentifier();

  @Nullable
  InstanceArguments getInstanceArguments();

  @Nullable
  InstanceName getInstanceName();

  @Nullable
  PsiElement getDoubleColon();

  @Nullable
  PsiElement getRightFatArrow();

}
