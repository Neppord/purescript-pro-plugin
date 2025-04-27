// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.impl;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.lang.ASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiElementVisitor;
import com.intellij.psi.util.PsiTreeUtil;
import static se.peopleandcode.purescriptpro.gen.PurescriptTokens.*;
import com.intellij.extapi.psi.StubBasedPsiElementBase;
import se.peopleandcode.purescriptpro.stubs.PurescriptModuleHeadStub;
import se.peopleandcode.purescriptpro.gen.psi.*;
import com.intellij.psi.stubs.IStubElementType;
import com.intellij.psi.tree.IElementType;

public class PurescriptModuleHeadImpl extends StubBasedPsiElementBase<PurescriptModuleHeadStub> implements PurescriptModuleHead {

  public PurescriptModuleHeadImpl(@NotNull PurescriptModuleHeadStub stub, @NotNull IStubElementType<?, ?> type) {
    super(stub, type);
  }

  public PurescriptModuleHeadImpl(@NotNull ASTNode node) {
    super(node);
  }

  public PurescriptModuleHeadImpl(PurescriptModuleHeadStub stub, IElementType type, ASTNode node) {
    super(stub, type, node);
  }

  public void accept(@NotNull PurescriptVisitor visitor) {
    visitor.visitModuleHead(this);
  }

  @Override
  public void accept(@NotNull PsiElementVisitor visitor) {
    if (visitor instanceof PurescriptVisitor) accept((PurescriptVisitor)visitor);
    else super.accept(visitor);
  }

  @Override
  @Nullable
  public PurescriptExports getExports() {
    return PsiTreeUtil.getChildOfType(this, PurescriptExports.class);
  }

  @Override
  @NotNull
  public PurescriptModuleName getModuleName() {
    return notNullChild(PsiTreeUtil.getChildOfType(this, PurescriptModuleName.class));
  }

}
