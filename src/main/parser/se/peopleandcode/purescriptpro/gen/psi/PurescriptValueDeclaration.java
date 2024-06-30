// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptValueDeclaration extends PsiElement {

  @NotNull
  List<PurescriptIdent> getIdentList();

  @NotNull
  List<PurescriptQualIdent> getQualIdentList();

  @NotNull
  List<PurescriptQualOp> getQualOpList();

  @NotNull
  List<PurescriptQualProperName> getQualProperNameList();

  @NotNull
  List<PurescriptQualSymbol> getQualSymbolList();

}
