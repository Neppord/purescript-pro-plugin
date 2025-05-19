// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface BinderAtom extends PsiElement {

  @Nullable
  ArrayBinder getArrayBinder();

  @Nullable
  Binder getBinder();

  @Nullable
  NamedBinder getNamedBinder();

  @Nullable
  QualifiedProperName getQualifiedProperName();

  @Nullable
  RecordBinder getRecordBinder();

  @Nullable
  TypeHint getTypeHint();

  @Nullable
  Wildcard getWildcard();

  @Nullable
  PsiElement getChar();

  @Nullable
  PsiElement getInt();

  @Nullable
  PsiElement getNumber();

  @Nullable
  PsiElement getRawString();

  @Nullable
  PsiElement getString();

}
