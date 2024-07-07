// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptDeclarations extends PsiElement {

  @NotNull
  List<PurescriptClassDeclaration> getClassDeclarationList();

  @NotNull
  List<PurescriptDataDeclaration> getDataDeclarationList();

  @NotNull
  List<PurescriptDeriveDeclaration> getDeriveDeclarationList();

  @NotNull
  List<PurescriptDeriveNewTypeDeclaration> getDeriveNewTypeDeclarationList();

  @NotNull
  List<PurescriptForeignImportDataDeclaration> getForeignImportDataDeclarationList();

  @NotNull
  List<PurescriptForeignImportDeclaration> getForeignImportDeclarationList();

  @NotNull
  List<PurescriptHole> getHoleList();

  @NotNull
  List<PurescriptIdentifier> getIdentifierList();

  @NotNull
  List<PurescriptInstanceDeclaration> getInstanceDeclarationList();

  @NotNull
  List<PurescriptInt> getIntList();

  @NotNull
  List<PurescriptNewtypeDeclaration> getNewtypeDeclarationList();

  @NotNull
  List<PurescriptProperName> getProperNameList();

  @NotNull
  List<PurescriptQualifiedOperator> getQualifiedOperatorList();

  @NotNull
  List<PurescriptQualifiedProperName> getQualifiedProperNameList();

  @NotNull
  List<PurescriptQualifiedSymbol> getQualifiedSymbolList();

  @NotNull
  List<PurescriptString> getStringList();

  @NotNull
  List<PurescriptTypeDeclaration> getTypeDeclarationList();

  @NotNull
  List<PurescriptValueDeclaration> getValueDeclarationList();

  @NotNull
  List<PurescriptValueSignatureDeclaration> getValueSignatureDeclarationList();

  @NotNull
  List<PurescriptWildcard> getWildcardList();

}
