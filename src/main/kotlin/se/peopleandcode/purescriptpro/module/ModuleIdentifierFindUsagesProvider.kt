package se.peopleandcode.purescriptpro.module

import com.intellij.lang.findUsages.FindUsagesProvider
import com.intellij.psi.PsiElement
import org.jetbrains.annotations.Nls
import org.jetbrains.annotations.NonNls
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier

class ModuleIdentifierFindUsagesProvider: FindUsagesProvider {
    override fun canFindUsagesFor(psiElement: PsiElement): Boolean = psiElement is ModuleIdentifier
    override fun getHelpId(psiElement: PsiElement): @NonNls String? = null
    override fun getType(element: PsiElement): @Nls String = "Module"
    override fun getDescriptiveName(element: PsiElement): @Nls String = "Module ${element.text}"
    override fun getNodeText(element: PsiElement, useFullName: Boolean): @Nls String = element.text
}