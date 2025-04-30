package se.peopleandcode.purescriptpro.stubs

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.PurescriptStubElementType
import se.peopleandcode.purescriptpro.gen.impl.PurescriptModuleHeadImpl
import se.peopleandcode.purescriptpro.gen.psi.PurescriptModuleHead

object ModuleHeadElementType :
    PurescriptStubElementType<ModuleHeadStub, PurescriptModuleHead>("MODULE_HEAD") {
    override fun createPsi(stub: ModuleHeadStub) =
        PurescriptModuleHeadImpl(stub, this)

    override fun createStub(
        psi: PurescriptModuleHead,
        parentStub: StubElement<out PsiElement?>?
    ): ModuleHeadStub =
        ModuleHeadStub(psi.moduleIdentifier.text, parentStub)

    override fun serialize(stub: ModuleHeadStub, dataStream: StubOutputStream) {
        dataStream.writeName(stub.moduleName)
    }

    override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): ModuleHeadStub =
        ModuleHeadStub(
            dataStream.readNameString()!!,
            parentStub
        )

    override fun indexStub(stub: ModuleHeadStub, sink: IndexSink) {
    }
}