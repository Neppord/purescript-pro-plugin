package se.peopleandcode.purescriptpro.module

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.*
import se.peopleandcode.purescriptpro.gen.impl.ValueExportImpl
import se.peopleandcode.purescriptpro.gen.psi.ValueExport
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ValueExportMixin :
    PurescriptStubBasedPsiElement<ValueExportMixin.Stub>,
    ValueExport
{
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    class Stub(parent: StubElement<out PsiElement?>?, val name: String) :
        PurescriptStubElement<ValueExport>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ValueExport>("VALUE_EXPORT") {

        override fun createPsi(stub: Stub) = ValueExportImpl(stub, this)

        override fun createStub(psi: ValueExport, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(parentStub, psi.text)

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.name)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(parentStub, dataStream.readNameString()!!)

        override fun indexStub(stub: Stub, sink: IndexSink) {
            //sink.occurrence(moduleIdentifierKey, stub.name)
        }

    }

    override fun getName(): String = stub?.name ?: text

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
