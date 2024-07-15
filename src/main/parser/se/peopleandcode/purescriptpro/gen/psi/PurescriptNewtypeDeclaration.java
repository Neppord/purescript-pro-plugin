// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptNewtypeDeclaration extends PurescriptDeclaration {

  @Nullable
  PurescriptHoleType getHoleType();

  @NotNull
  List<PurescriptIdentifier> getIdentifierList();

  @NotNull
  List<PurescriptProperName> getProperNameList();

  @NotNull
  List<PurescriptQualifiedOperator> getQualifiedOperatorList();

  @Nullable
  PurescriptQualifiedProperName getQualifiedProperName();

  @Nullable
  PurescriptQualifiedSymbol getQualifiedSymbol();

  @NotNull
  List<PurescriptTypeHint> getTypeHintList();

  @NotNull
  List<PurescriptValueSignature> getValueSignatureList();

  @Nullable
  PurescriptWildcard getWildcard();

  @Nullable
  PsiElement getInt();

  @Nullable
  PsiElement getRawString();

  @Nullable
  PsiElement getString();

}
