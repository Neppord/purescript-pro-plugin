// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptModuleHeader extends PsiElement {

  @NotNull
  List<PurescriptExport> getExportList();

  @NotNull
  PurescriptImports getImports();

  @NotNull
  PurescriptModuleName getModuleName();

  @Nullable
  PsiElement getEnd();

}
