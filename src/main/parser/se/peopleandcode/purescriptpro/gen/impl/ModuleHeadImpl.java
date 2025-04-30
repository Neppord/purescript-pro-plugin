// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import se.peopleandcode.purescriptpro.stubs.ModuleHeadMixin;
import se.peopleandcode.purescriptpro.gen.psi.*;
import com.intellij.psi.stubs.IStubElementType;
import se.peopleandcode.purescriptpro.stubs.ModuleHeadStub;

public class ModuleHeadImpl extends ModuleHeadMixin implements ModuleHead {

  public ModuleHeadImpl(ASTNode node) {
    super(node);
  }

  public ModuleHeadImpl(ModuleHeadStub stub, IStubElementType stubType) {
    super(stub, stubType);
  }

  public void accept(@NotNull Visitor visitor) {
    visitor.visitModuleHead(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof Visitor) accept((Visitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public Exports getExports() {
    return PsiTreeUtil.getChildOfType(this, Exports.class);
  }

  @Override
  @NotNull
  public ModuleIdentifier getModuleIdentifier() {
    return notNullChild(PsiTreeUtil.getStubChildOfType(this, ModuleIdentifier.class));
  }

}
