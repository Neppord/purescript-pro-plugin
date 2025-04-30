// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.stubs.ModuleIdentifierMixin;
import se.peopleandcode.purescriptpro.gen.psi.*;
import com.intellij.psi.stubs.IStubElementType;
import se.peopleandcode.purescriptpro.stubs.ModuleIdentifierStub;

public class PurescriptModuleIdentifierImpl extends ModuleIdentifierMixin implements PurescriptModuleIdentifier {

  public PurescriptModuleIdentifierImpl(ASTNode node) {
    super(node);
  }

  public PurescriptModuleIdentifierImpl(ModuleIdentifierStub stub, IStubElementType stubType) {
    super(stub, stubType);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitModuleIdentifier(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

}
