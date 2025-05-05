package se.peopleandcode.purescriptpro.value

import com.intellij.lang.findUsages.FindUsagesProvider
import com.intellij.psi.PsiElement
import org.jetbrains.annotations.Nls
import org.jetbrains.annotations.NonNls
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration

class ValueGroupFindUsagesProvider: FindUsagesProvider {
    override fun canFindUsagesFor(psiElement: PsiElement): Boolean = psiElement is ValueGroupDeclaration
    override fun getHelpId(psiElement: PsiElement): @NonNls String? = null
    override fun getType(element: PsiElement): @Nls String = "Value Declaration"
    override fun getDescriptiveName(element: PsiElement): @Nls String = when(element) {
        is ValueGroupDeclarationMixin -> "Value Declaration ${element.name}"
        else -> "Value Declaration ${element.text}"
    }
    override fun getNodeText(element: PsiElement, useFullName: Boolean): @Nls String = when(element) {
        is ValueGroupDeclarationMixin -> element.name ?: element.text
        else -> element.text
    }
}