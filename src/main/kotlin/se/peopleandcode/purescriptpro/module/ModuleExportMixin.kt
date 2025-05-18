package se.peopleandcode.purescriptpro.module

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.*
import se.peopleandcode.purescriptpro.gen.impl.ModuleExportImpl
import se.peopleandcode.purescriptpro.gen.psi.ModuleExport
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ModuleExportMixin :
    PurescriptStubBasedPsiElement<ModuleExportMixin.Stub>,
    ModuleExport
{
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    class Stub(parent: StubElement<out PsiElement?>?, val moduleName: String) :
        PurescriptStubElement<ModuleExport>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ModuleExport>("MODULE_EXPORT") {

        override fun createPsi(stub: Stub) = ModuleExportImpl(stub, this)

        override fun createStub(psi: ModuleExport, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(parentStub, psi.moduleReference.text)

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.moduleName)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(parentStub, dataStream.readNameString()!!)

        override fun indexStub(stub: Stub, sink: IndexSink) {
            //sink.occurrence(moduleIdentifierKey, stub.name)
        }

    }

    override fun getName(): String = stub?.moduleName ?: moduleReference.text

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
