// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptForeignImportDataDeclaration extends PsiElement {

  @NotNull
  List<PurescriptHole> getHoleList();

  @NotNull
  List<PurescriptIdentifier> getIdentifierList();

  @NotNull
  List<PurescriptInt> getIntList();

  @NotNull
  PurescriptProperName getProperName();

  @NotNull
  List<PurescriptQualifiedOperator> getQualifiedOperatorList();

  @NotNull
  List<PurescriptQualifiedProperName> getQualifiedProperNameList();

  @NotNull
  List<PurescriptQualifiedSymbol> getQualifiedSymbolList();

  @NotNull
  List<PurescriptString> getStringList();

  @NotNull
  List<PurescriptWildcard> getWildcardList();

}
