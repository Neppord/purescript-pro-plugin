// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import com.intellij.extapi.psi.ASTWrapperPsiElement;
import se.peopleandcode.purescriptpro.gen.psi.*;

public class DeclarationsImpl extends ASTWrapperPsiElement implements Declarations {

  public DeclarationsImpl(@NotNull ASTNode node) {
    super(node);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitDeclarations(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<ClassDeclaration> getClassDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ClassDeclaration.class);
  }

  @Override
  @NotNull
  public List<ClassSignatureDeclaration> getClassSignatureDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ClassSignatureDeclaration.class);
  }

  @Override
  @NotNull
  public List<DataDeclaration> getDataDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, DataDeclaration.class);
  }

  @Override
  @NotNull
  public List<DataSignatureDeclaration> getDataSignatureDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, DataSignatureDeclaration.class);
  }

  @Override
  @NotNull
  public List<DeriveDeclaration> getDeriveDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, DeriveDeclaration.class);
  }

  @Override
  @NotNull
  public List<DeriveNewTypeDeclaration> getDeriveNewTypeDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, DeriveNewTypeDeclaration.class);
  }

  @Override
  @NotNull
  public List<FixityDeclaration> getFixityDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, FixityDeclaration.class);
  }

  @Override
  @NotNull
  public List<ForeignImportDataDeclaration> getForeignImportDataDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ForeignImportDataDeclaration.class);
  }

  @Override
  @NotNull
  public List<ForeignImportDeclaration> getForeignImportDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ForeignImportDeclaration.class);
  }

  @Override
  @NotNull
  public List<ForeignImportKindDeclaration> getForeignImportKindDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, ForeignImportKindDeclaration.class);
  }

  @Override
  @NotNull
  public List<InstanceDeclaration> getInstanceDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, InstanceDeclaration.class);
  }

  @Override
  @NotNull
  public List<NewtypeDeclaration> getNewtypeDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, NewtypeDeclaration.class);
  }

  @Override
  @NotNull
  public List<NewtypeSignatureDeclaration> getNewtypeSignatureDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, NewtypeSignatureDeclaration.class);
  }

  @Override
  @NotNull
  public List<RoleDeclaration> getRoleDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, RoleDeclaration.class);
  }

  @Override
  @NotNull
  public List<TypeDeclaration> getTypeDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, TypeDeclaration.class);
  }

  @Override
  @NotNull
  public List<TypeSignatureDeclaration> getTypeSignatureDeclarationList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, TypeSignatureDeclaration.class);
  }

}
