// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptValueDeclaration extends PurescriptDeclaration {

  @NotNull
  List<PurescriptArrayBinder> getArrayBinderList();

  @NotNull
  List<PurescriptBinder> getBinderList();

  @NotNull
  List<PurescriptExpression> getExpressionList();

  @NotNull
  List<PurescriptGuard> getGuardList();

  @NotNull
  List<PurescriptIdentifier> getIdentifierList();

  @NotNull
  List<PurescriptQualifiedProperName> getQualifiedProperNameList();

  @NotNull
  List<PurescriptRecordBinder> getRecordBinderList();

  @NotNull
  List<PurescriptTypeHint> getTypeHintList();

  @NotNull
  List<PurescriptWhereBody> getWhereBodyList();

  @NotNull
  List<PurescriptWildcard> getWildcardList();

}
