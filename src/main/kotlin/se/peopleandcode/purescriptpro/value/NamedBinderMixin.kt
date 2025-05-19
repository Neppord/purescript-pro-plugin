package se.peopleandcode.purescriptpro.value

import com.intellij.extapi.psi.ASTWrapperPsiElement
import com.intellij.lang.ASTNode
import com.intellij.openapi.util.NlsSafe
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiNameIdentifierOwner
import com.intellij.psi.stubs.*
import se.peopleandcode.purescriptpro.file.PurescriptFile
import se.peopleandcode.purescriptpro.file.PurescriptFileStub
import se.peopleandcode.purescriptpro.gen.impl.ValueGroupDeclarationImpl
import se.peopleandcode.purescriptpro.gen.psi.Declarations
import se.peopleandcode.purescriptpro.gen.psi.NamedBinder
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.indexes.Find
import se.peopleandcode.purescriptpro.indexes.topLevelValueKey
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class NamedBinderMixin(node: ASTNode) :
    NamedBinder,
    PsiNameIdentifierOwner,
    ASTWrapperPsiElement(node)
    {
    override fun setName(name: @NlsSafe String): PsiElement? = null
    override fun getName(): String? = nameIdentifier.text
    override fun getNameIdentifier(): PsiElement = identifier
}
