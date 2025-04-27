package se.peopleandcode.purescriptpro

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubElement

abstract class PurescriptStubElementType<StubT : StubElement<*>, PsiT : PsiElement>(debugName: String):
    IStubElementType<StubT, PsiT>(debugName, PurescriptLanguage) {

    override fun getExternalId(): String {
        return "purescript.$this"
    }
}