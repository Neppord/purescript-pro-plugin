// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface ClassDeclaration extends Declaration {

  @NotNull
  List<Constraints> getConstraintsList();

  @NotNull
  List<Identifier> getIdentifierList();

  @NotNull
  ProperName getProperName();

  @NotNull
  List<ValueSignature> getValueSignatureList();

}
