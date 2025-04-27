// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.gen.psi.*;

public class PurescriptClassDeclarationImpl extends PurescriptDeclarationImpl implements PurescriptClassDeclaration {

  public PurescriptClassDeclarationImpl(@NotNull ASTNode node) {
    super(node);
  }

  @Override
  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitClassDeclaration(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @NotNull
  public List<PurescriptConstraints> getConstraintsList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptConstraints.class);
  }

  @Override
  @NotNull
  public List<PurescriptIdentifier> getIdentifierList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptIdentifier.class);
  }

  @Override
  @NotNull
  public PurescriptProperName getProperName() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, PurescriptProperName.class));
  }

  @Override
  @NotNull
  public List<PurescriptValueSignature> getValueSignatureList() {
    return PsiTreeUtil.getChildrenOfTypeAsList(this, PurescriptValueSignature.class);
  }

}
