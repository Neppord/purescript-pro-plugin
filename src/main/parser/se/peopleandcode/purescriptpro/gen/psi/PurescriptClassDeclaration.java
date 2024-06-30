// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptClassDeclaration extends PsiElement {

  @NotNull
  List<PurescriptIdent> getIdentList();

  @Nullable
  PurescriptProperName getProperName();

  @NotNull
  List<PurescriptValueSignature> getValueSignatureList();

}
