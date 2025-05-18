package se.peopleandcode.purescriptpro.module

import com.intellij.lang.ASTNode
import com.intellij.openapi.util.NlsSafe
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiNamedElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.gen.impl.ModuleIdentifierImpl
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier
import se.peopleandcode.purescriptpro.indexes.moduleIdentifierKey
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ModuleIdentifierMixin :
    PurescriptStubBasedPsiElement<ModuleIdentifierMixin.Stub>,
    ModuleIdentifier,
    PsiNamedElement
{
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    class Stub(val moduleName: String, parent: StubElement<out PsiElement?>?) :
        PurescriptStubElement<ModuleIdentifier>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ModuleIdentifier>("MODULE_NAME") {

        override fun createPsi(stub: Stub) = ModuleIdentifierImpl(stub, this)

        override fun createStub(psi: ModuleIdentifier, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(psi.text, parentStub)

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.moduleName)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                dataStream.readNameString()!!,
                parentStub
            )

        override fun indexStub(stub: Stub, sink: IndexSink) {
            sink.occurrence(moduleIdentifierKey, stub.moduleName)
        }

    }

    override fun getName(): String? {
        return stub?.moduleName ?: text
    }

    override fun setName(name: @NlsSafe String): PsiElement? {
        return null
    }

    override fun getTextOffset(): Int {
        return lastChild.textOffset
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
