// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptNewtypeDeclaration extends PsiElement {

  @NotNull
  List<PurescriptIdent> getIdentList();

  @NotNull
  List<PurescriptProperName> getProperNameList();

  @NotNull
  List<PurescriptQualOp> getQualOpList();

  @Nullable
  PurescriptQualProperName getQualProperName();

  @Nullable
  PurescriptQualSymbol getQualSymbol();

  @NotNull
  List<PurescriptValueSignature> getValueSignatureList();

  @Nullable
  PsiElement getLitInt();

  @Nullable
  PsiElement getLitRawString();

  @Nullable
  PsiElement getLitString();

}
