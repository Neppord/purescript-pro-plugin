// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface Binder extends PsiElement {

  @NotNull
  List<ArrayBinder> getArrayBinderList();

  @NotNull
  List<Binder> getBinderList();

  @NotNull
  List<Identifier> getIdentifierList();

  @NotNull
  List<QualifiedOperator> getQualifiedOperatorList();

  @NotNull
  List<QualifiedProperName> getQualifiedProperNameList();

  @NotNull
  List<RecordBinder> getRecordBinderList();

  @NotNull
  List<TypeHint> getTypeHintList();

  @NotNull
  List<Wildcard> getWildcardList();

}
