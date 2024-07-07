// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptNewtypeDeclaration extends PsiElement {

  @Nullable
  PurescriptHoleExpression getHoleExpression();

  @NotNull
  List<PurescriptIdentifier> getIdentifierList();

  @Nullable
  PurescriptInt getInt();

  @NotNull
  List<PurescriptProperName> getProperNameList();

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

  @NotNull
  List<PurescriptValueSignature> getValueSignatureList();

  @Nullable
  PurescriptWildcard getWildcard();

}
