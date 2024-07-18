// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptNewtypeDeclaration extends PurescriptDeclaration {

  @NotNull
  List<PurescriptIdentifier> getIdentifierList();

  @NotNull
  List<PurescriptProperName> getProperNameList();

  @Nullable
  PurescriptType getType();

  @NotNull
  List<PurescriptValueSignature> getValueSignatureList();

}
