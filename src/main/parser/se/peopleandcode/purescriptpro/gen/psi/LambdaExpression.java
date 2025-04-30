// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface LambdaExpression extends Expression {

  @NotNull
  List<ArrayBinder> getArrayBinderList();

  @NotNull
  List<Binder> getBinderList();

  @Nullable
  Expression getExpression();

  @NotNull
  List<Identifier> getIdentifierList();

  @NotNull
  List<QualifiedProperName> getQualifiedProperNameList();

  @NotNull
  List<RecordBinder> getRecordBinderList();

  @NotNull
  List<TypeHint> getTypeHintList();

  @NotNull
  List<Wildcard> getWildcardList();

  @NotNull
  PsiElement getRightArrow();

}
