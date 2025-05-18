package se.peopleandcode.purescriptpro.module

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiReference
import com.intellij.psi.PsiReferenceBase
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubIndex
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.gen.impl.ModuleReferenceImpl
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier
import se.peopleandcode.purescriptpro.gen.psi.ModuleReference
import se.peopleandcode.purescriptpro.indexes.moduleIdentifierKey
import se.peopleandcode.purescriptpro.indexes.moduleReferenceKey
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ModuleReferenceMixin : PurescriptStubBasedPsiElement<ModuleReferenceMixin.Stub>, ModuleReference {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    class Stub(val moduleName: String, parent: StubElement<out PsiElement?>?) :
        PurescriptStubElement<ModuleReference>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ModuleReference>("MODULE_REFERENCE") {

        override fun createPsi(stub: Stub) = ModuleReferenceImpl(stub, this)

        override fun createStub(psi: ModuleReference, parentStub: StubElement<out PsiElement?>?): Stub =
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
            sink.occurrence(moduleReferenceKey, stub.moduleName)
        }

    }


    override fun getReference(): PsiReference? {
        val indexKey = moduleIdentifierKey
        val moduleName = stub?.moduleName ?: text
        val scope = null
        val idFilter = null
        val requiredClass = ModuleIdentifier::class.java
        val elements = StubIndex.getElements(indexKey, moduleName, project, scope, idFilter, requiredClass)
        return elements.firstOrNull()?.let {
            PsiReferenceBase.Immediate(this, it)
        }
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
