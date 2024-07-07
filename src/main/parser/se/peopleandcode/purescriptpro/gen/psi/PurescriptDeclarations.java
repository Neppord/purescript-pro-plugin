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
  List<PurescriptInstanceDeclaration> getInstanceDeclarationList();

  @NotNull
  List<PurescriptNewtypeDeclaration> getNewtypeDeclarationList();

  @NotNull
  List<PurescriptProperName> getProperNameList();

  @NotNull
  List<PurescriptTypeDeclaration> getTypeDeclarationList();

  @NotNull
  List<PurescriptTypeHint> getTypeHintList();

  @NotNull
  List<PurescriptValueDeclaration> getValueDeclarationList();

  @NotNull
  List<PurescriptValueSignatureDeclaration> getValueSignatureDeclarationList();

}
