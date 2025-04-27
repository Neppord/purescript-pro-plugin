package se.peopleandcode.purescriptpro.stubs

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.PurescriptStubElementType
import se.peopleandcode.purescriptpro.gen.impl.PurescriptModuleHeadImpl
import se.peopleandcode.purescriptpro.gen.psi.PurescriptModuleHead

object PurescriptModuleHeadElementType :
    PurescriptStubElementType<PurescriptModuleHeadStub, PurescriptModuleHead>("MODULE_HEAD") {
    override fun createPsi(stub: PurescriptModuleHeadStub) =
        PurescriptModuleHeadImpl(stub, this)

    override fun createStub(
        psi: PurescriptModuleHead,
        parentStub: StubElement<out PsiElement?>?
    ): PurescriptModuleHeadStub =
        PurescriptModuleHeadStub(psi.moduleName.text, parentStub)

    override fun serialize(stub: PurescriptModuleHeadStub, dataStream: StubOutputStream) {
        dataStream.writeName(stub.moduleName)
    }

    override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): PurescriptModuleHeadStub =
        PurescriptModuleHeadStub(
            dataStream.readNameString()!!,
            parentStub
        )

    override fun indexStub(stub: PurescriptModuleHeadStub, sink: IndexSink) {
        sink.occurrence(moduleNameIndexKey, stub.moduleName)
    }
}