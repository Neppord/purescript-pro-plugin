// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptAtExpression extends PurescriptExpression {

  @NotNull
  PurescriptExpression getExpression();

  @Nullable
  PurescriptHoleType getHoleType();

  @Nullable
  PurescriptIdentifier getIdentifier();

  @NotNull
  List<PurescriptQualifiedOperator> getQualifiedOperatorList();

  @Nullable
  PurescriptQualifiedProperName getQualifiedProperName();

  @Nullable
  PurescriptQualifiedSymbol getQualifiedSymbol();

  @NotNull
  List<PurescriptTypeHint> getTypeHintList();

  @Nullable
  PurescriptWildcard getWildcard();

  @Nullable
  PsiElement getInt();

  @Nullable
  PsiElement getRawString();

  @Nullable
  PsiElement getString();

}
