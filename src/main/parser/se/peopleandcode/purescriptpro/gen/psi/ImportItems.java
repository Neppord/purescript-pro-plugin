// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;
import com.intellij.psi.StubBasedPsiElement;
import se.peopleandcode.purescriptpro.imports.ImportItemsMixin.Stub;

public interface ImportItems extends PsiElement, StubBasedPsiElement<Stub> {

  @NotNull
  List<ClassImportItem> getClassImportItemList();

  @NotNull
  List<KindImportItem> getKindImportItemList();

  @NotNull
  List<SymbolImportItem> getSymbolImportItemList();

  @NotNull
  List<TypeImportItem> getTypeImportItemList();

  @NotNull
  List<TypeSymbolImportItem> getTypeSymbolImportItemList();

  @NotNull
  List<ValueImportItem> getValueImportItemList();

}
