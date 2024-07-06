// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;

public interface PurescriptExpression extends PsiElement {

  @NotNull
  List<PurescriptArrayBinder> getArrayBinderList();

  @NotNull
  List<PurescriptBinder> getBinderList();

  @NotNull
  List<PurescriptBoolean> getBooleanList();

  @NotNull
  List<PurescriptCaseExpression> getCaseExpressionList();

  @NotNull
  List<PurescriptChar> getCharList();

  @NotNull
  List<PurescriptDoBlock> getDoBlockList();

  @NotNull
  List<PurescriptDoStatements> getDoStatementsList();

  @NotNull
  List<PurescriptExpression> getExpressionList();

  @NotNull
  List<PurescriptHole> getHoleList();

  @NotNull
  List<PurescriptIdentifier> getIdentifierList();

  @NotNull
  List<PurescriptIfExpression> getIfExpressionList();

  @NotNull
  List<PurescriptInt> getIntList();

  @NotNull
  List<PurescriptNumber> getNumberList();

  @NotNull
  List<PurescriptQualifiedIdentifier> getQualifiedIdentifierList();

  @NotNull
  List<PurescriptQualifiedOperator> getQualifiedOperatorList();

  @NotNull
  List<PurescriptQualifiedProperName> getQualifiedProperNameList();

  @NotNull
  List<PurescriptQualifiedSymbol> getQualifiedSymbolList();

  @NotNull
  List<PurescriptRecordBinder> getRecordBinderList();

  @NotNull
  List<PurescriptString> getStringList();

  @NotNull
  List<PurescriptValueDeclaration> getValueDeclarationList();

  @NotNull
  List<PurescriptValueSignature> getValueSignatureList();

  @NotNull
  List<PurescriptWhereBody> getWhereBodyList();

  @NotNull
  List<PurescriptWildcard> getWildcardList();

}
