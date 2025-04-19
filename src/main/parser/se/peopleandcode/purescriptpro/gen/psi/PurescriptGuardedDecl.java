// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptGuardedDecl extends PsiElement {

  @Nullable
  PurescriptExpression getExpression();

  @NotNull
  List<PurescriptGuardedDeclExpr> getGuardedDeclExprList();

  @Nullable
  PurescriptWhereBody getWhereBody();

}
