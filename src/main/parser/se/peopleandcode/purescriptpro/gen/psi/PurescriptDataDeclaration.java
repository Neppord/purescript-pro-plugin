// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptDataDeclaration extends PsiElement {

  @NotNull
  List<PurescriptHoleExpression> getHoleExpressionList();

  @NotNull
  List<PurescriptIdentifier> getIdentifierList();

  @NotNull
  List<PurescriptInt> getIntList();

  @NotNull
  List<PurescriptProperName> getProperNameList();

  @NotNull
  List<PurescriptQualifiedOperator> getQualifiedOperatorList();

  @NotNull
  List<PurescriptQualifiedProperName> getQualifiedProperNameList();

  @NotNull
  List<PurescriptQualifiedSymbol> getQualifiedSymbolList();

  @NotNull
  List<PurescriptString> getStringList();

  @NotNull
  List<PurescriptTypeHint> getTypeHintList();

  @NotNull
  List<PurescriptValueSignature> getValueSignatureList();

  @NotNull
  List<PurescriptWildcard> getWildcardList();

}
