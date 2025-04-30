package se.peopleandcode.purescriptpro.stubs

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.PurescriptStubElementType
import se.peopleandcode.purescriptpro.gen.impl.PurescriptModuleIdentifierImpl
import se.peopleandcode.purescriptpro.gen.psi.PurescriptModuleIdentifier

object ModuleIdentifierElementType :
    PurescriptStubElementType<ModuleIdentifierStub, PurescriptModuleIdentifier>("MODULE_NAME") {
    override fun createPsi(stub: ModuleIdentifierStub) =
        PurescriptModuleIdentifierImpl(stub, this)

    override fun createStub(
        psi: PurescriptModuleIdentifier,
        parentStub: StubElement<out PsiElement?>?
    ): ModuleIdentifierStub =
        ModuleIdentifierStub(psi.text, parentStub)

    override fun serialize(stub: ModuleIdentifierStub, dataStream: StubOutputStream) {
        dataStream.writeName(stub.moduleName)
    }

    override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): ModuleIdentifierStub =
        ModuleIdentifierStub(
            dataStream.readNameString()!!,
            parentStub
        )

    override fun indexStub(stub: ModuleIdentifierStub, sink: IndexSink) {
        sink.occurrence(moduleIdentifierKey, stub.moduleName)
    }

}