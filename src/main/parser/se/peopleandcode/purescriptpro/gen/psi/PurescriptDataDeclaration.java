// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptDataDeclaration extends PsiElement {

  @NotNull
  List<PurescriptIdent> getIdentList();

  @NotNull
  List<PurescriptProperName> getProperNameList();

  @NotNull
  List<PurescriptQualOp> getQualOpList();

  @NotNull
  List<PurescriptQualProperName> getQualProperNameList();

  @NotNull
  List<PurescriptQualSymbol> getQualSymbolList();

  @NotNull
  List<PurescriptValueSignature> getValueSignatureList();

}
