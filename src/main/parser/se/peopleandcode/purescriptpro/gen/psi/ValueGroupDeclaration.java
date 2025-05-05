// This is a generated file. Not intended for manual editing.
package se.peopleandcode.purescriptpro.gen.psi;

import java.util.List;
import org.jetbrains.annotations.*;
import com.intellij.psi.PsiElement;
import com.intellij.psi.PsiNameIdentifierOwner;
import com.intellij.psi.StubBasedPsiElement;
import se.peopleandcode.purescriptpro.value.ValueGroupDeclarationMixin.Stub;

public interface ValueGroupDeclaration extends PsiNameIdentifierOwner, StubBasedPsiElement<Stub> {

  @NotNull
  List<ValueDeclaration> getValueDeclarationList();

  @NotNull
  List<ValueSignatureDeclaration> getValueSignatureDeclarationList();

}
