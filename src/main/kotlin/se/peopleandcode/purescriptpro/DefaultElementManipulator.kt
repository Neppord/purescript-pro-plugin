package se.peopleandcode.purescriptpro

import com.intellij.openapi.util.TextRange
import com.intellij.psi.AbstractElementManipulator
import com.intellij.psi.PsiElement

class DefaultElementManipulator: AbstractElementManipulator<PsiElement>() {
    override fun handleContentChange(
        element: PsiElement,
        range: TextRange,
        newContent: String?
    ): PsiElement? = null
}