// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface Declarations extends PsiElement {

  @NotNull
  List<ClassDeclaration> getClassDeclarationList();

  @NotNull
  List<ClassSignatureDeclaration> getClassSignatureDeclarationList();

  @NotNull
  List<DataDeclaration> getDataDeclarationList();

  @NotNull
  List<DataSignatureDeclaration> getDataSignatureDeclarationList();

  @NotNull
  List<DeriveDeclaration> getDeriveDeclarationList();

  @NotNull
  List<DeriveNewTypeDeclaration> getDeriveNewTypeDeclarationList();

  @NotNull
  List<FixityDeclaration> getFixityDeclarationList();

  @NotNull
  List<ForeignImportDataDeclaration> getForeignImportDataDeclarationList();

  @NotNull
  List<ForeignImportDeclaration> getForeignImportDeclarationList();

  @NotNull
  List<ForeignImportKindDeclaration> getForeignImportKindDeclarationList();

  @NotNull
  List<InstanceDeclaration> getInstanceDeclarationList();

  @NotNull
  List<NewtypeDeclaration> getNewtypeDeclarationList();

  @NotNull
  List<NewtypeSignatureDeclaration> getNewtypeSignatureDeclarationList();

  @NotNull
  List<RoleDeclaration> getRoleDeclarationList();

  @NotNull
  List<TypeDeclaration> getTypeDeclarationList();

  @NotNull
  List<TypeSignatureDeclaration> getTypeSignatureDeclarationList();

}
