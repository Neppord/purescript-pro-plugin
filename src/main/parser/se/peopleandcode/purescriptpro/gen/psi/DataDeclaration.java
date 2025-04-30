// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface DataDeclaration extends Declaration {

  @NotNull
  List<Identifier> getIdentifierList();

  @NotNull
  List<ProperName> getProperNameList();

  @NotNull
  List<Type> getTypeList();

  @NotNull
  List<ValueSignature> getValueSignatureList();

}
