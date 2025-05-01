package se.peopleandcode.purescriptpro.module

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType
import se.peopleandcode.purescriptpro.gen.impl.ModuleReferenceImpl
import se.peopleandcode.purescriptpro.gen.psi.ModuleReference

object ModuleReferenceElementType :
    PurescriptStubElementType<ModuleReferenceStub, ModuleReference>("MODULE_REFERENCE") {

    override fun createPsi(stub: ModuleReferenceStub) = ModuleReferenceImpl(stub, this)

    override fun createStub(psi: ModuleReference, parentStub: StubElement<out PsiElement?>?): ModuleReferenceStub =
        ModuleReferenceStub(psi.text, parentStub)

    override fun serialize(stub: ModuleReferenceStub, dataStream: StubOutputStream) {
        dataStream.writeName(stub.moduleName)
    }

    override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): ModuleReferenceStub =
        ModuleReferenceStub(
            dataStream.readNameString()!!,
            parentStub
        )

    override fun indexStub(stub: ModuleReferenceStub, sink: IndexSink) {
        sink.occurrence(moduleReferenceKey, stub.moduleName)
    }

}