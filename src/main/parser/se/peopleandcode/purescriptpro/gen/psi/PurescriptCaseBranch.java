// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptCaseBranch extends PsiElement {

  @NotNull
  List<PurescriptBinder> getBinderList();

  @NotNull
  List<PurescriptCaseBranchBody> getCaseBranchBodyList();

  @NotNull
  List<PurescriptGuard> getGuardList();

}
