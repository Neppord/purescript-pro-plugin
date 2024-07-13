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

  @Nullable
  PurescriptInt getInt();

  @NotNull
  List<PurescriptQualifiedOperator> getQualifiedOperatorList();

  @Nullable
  PurescriptQualifiedProperName getQualifiedProperName();

  @Nullable
  PurescriptQualifiedSymbol getQualifiedSymbol();

  @Nullable
  PurescriptString getString();

  @NotNull
  List<PurescriptTypeHint> getTypeHintList();

  @Nullable
  PurescriptWildcard getWildcard();

}
