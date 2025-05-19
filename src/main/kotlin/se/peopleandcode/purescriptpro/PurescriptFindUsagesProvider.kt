package se.peopleandcode.purescriptpro

import com.intellij.lang.findUsages.FindUsagesProvider
import com.intellij.psi.PsiElement
import org.jetbrains.annotations.Nls
import org.jetbrains.annotations.NonNls
import se.peopleandcode.purescriptpro.gen.impl.ValueGroupDeclarationImpl
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.module.ModuleIdentifierMixin
import se.peopleandcode.purescriptpro.value.ValueGroupDeclarationMixin

class PurescriptFindUsagesProvider: FindUsagesProvider {
    override fun canFindUsagesFor(psiElement: PsiElement): Boolean = when (psiElement) {
        is ModuleIdentifier -> true
        is ValueGroupDeclaration -> true
        else -> false
    }
    override fun getHelpId(psiElement: PsiElement): @NonNls String? = null
    override fun getType(element: PsiElement): @Nls String = when (element) {
        is ModuleIdentifier -> "Module"
        is ValueGroupDeclaration -> "Value"
        else -> ""
    }
    override fun getDescriptiveName(element: PsiElement): @Nls String = when(element) {
        is ModuleIdentifier -> element.text
        is ValueGroupDeclarationImpl -> "${element.moduleName}.${element.text}"
        else -> ""
    }
    override fun getNodeText(element: PsiElement, useFullName: Boolean): @Nls String = when(element) {
        is ModuleIdentifierMixin -> element.name ?: element.text
        is ValueGroupDeclarationMixin -> element.name ?: element.text
        else -> element.text
    }
}