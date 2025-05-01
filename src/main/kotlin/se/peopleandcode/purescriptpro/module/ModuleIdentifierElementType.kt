package se.peopleandcode.purescriptpro.module

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType
import se.peopleandcode.purescriptpro.gen.impl.ModuleIdentifierImpl
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier

object ModuleIdentifierElementType :
    PurescriptStubElementType<ModuleIdentifierStub, ModuleIdentifier>("MODULE_NAME") {

    override fun createPsi(stub: ModuleIdentifierStub) = ModuleIdentifierImpl(stub, this)

    override fun createStub(psi: ModuleIdentifier, parentStub: StubElement<out PsiElement?>?): ModuleIdentifierStub =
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