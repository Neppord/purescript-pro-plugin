// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;
import com.intellij.psi.StubBasedPsiElement;
import se.peopleandcode.purescriptpro.imports.ImportStub;

public interface ImportDecl extends PsiElement, StubBasedPsiElement<ImportStub> {

  @NotNull
  List<ImportItem> getImportItemList();

  @Nullable
  ModuleAlias getModuleAlias();

  @NotNull
  ModuleReference getModuleReference();

}
