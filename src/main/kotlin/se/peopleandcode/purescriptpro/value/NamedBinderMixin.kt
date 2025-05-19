package se.peopleandcode.purescriptpro.value

import com.intellij.extapi.psi.ASTWrapperPsiElement
import com.intellij.lang.ASTNode
import com.intellij.openapi.util.NlsSafe
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiNameIdentifierOwner
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.psi.search.LocalSearchScope
import com.intellij.psi.search.SearchScope
import com.intellij.psi.util.parentOfType
import se.peopleandcode.purescriptpro.gen.psi.NamedBinder
import se.peopleandcode.purescriptpro.gen.psi.ValueDeclaration

abstract class NamedBinderMixin(node: ASTNode) :
    NamedBinder,
    PsiNameIdentifierOwner,
    ASTWrapperPsiElement(node) {
    override fun setName(name: @NlsSafe String): PsiElement? = null
    override fun getName(): String? = nameIdentifier.text
    override fun getNameIdentifier(): PsiElement = identifier
    override fun getUseScope(): SearchScope {
        val scope = this.parentOfType<ValueDeclaration>()
            ?: containingFile
        return LocalSearchScope(scope)
    }
}
