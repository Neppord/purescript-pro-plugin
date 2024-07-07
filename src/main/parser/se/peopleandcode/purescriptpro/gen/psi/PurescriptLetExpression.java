// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptLetExpression extends PurescriptExpression {

  @NotNull
  List<PurescriptBinder> getBinderList();

  @NotNull
  List<PurescriptExpression> getExpressionList();

  @NotNull
  List<PurescriptValueDeclaration> getValueDeclarationList();

  @NotNull
  List<PurescriptValueSignature> getValueSignatureList();

  @NotNull
  List<PurescriptWhereBody> getWhereBodyList();

}
