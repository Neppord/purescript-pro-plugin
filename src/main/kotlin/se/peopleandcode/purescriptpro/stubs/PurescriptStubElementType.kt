package se.peopleandcode.purescriptpro.stubs

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.PurescriptLanguage

abstract class PurescriptStubElementType<StubT : StubElement<*>, PsiT : PsiElement>(debugName: String):
    IStubElementType<StubT, PsiT>(debugName, PurescriptLanguage) {

    override fun getExternalId(): String {
        return "purescript.$debugName"
    }
    override fun serialize(stub: StubT, dataStream: StubOutputStream) {}
    override fun indexStub(stub: StubT, sink: IndexSink) {}
}