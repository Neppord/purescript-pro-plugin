package se.peopleandcode.purescriptpro.imports

import com.intellij.extapi.psi.StubBasedPsiElementBase
import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import com.intellij.psi.util.elementType
import se.peopleandcode.purescriptpro.gen.impl.TypeImportItemImpl
import se.peopleandcode.purescriptpro.gen.psi.TypeImportItem
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class TypeImportItemMixin : StubBasedPsiElementBase<TypeImportItemMixin.Stub>, TypeImportItem {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }

    class Stub(
        parent: StubElement<out PsiElement?>?,
        val properName: String,
        val hasConstructors: Boolean,
    ) : StubBase<TypeImportItem>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, TypeImportItem>("TYPE_IMPORT_ITEM") {
        override fun createPsi(stub: Stub) = TypeImportItemImpl(stub, this)
        override fun createStub(psi: TypeImportItem, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(
                parentStub,
                psi.properName.text,
                psi.constructors != null
            )

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.properName)
            dataStream.writeBoolean(stub.hasConstructors)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                parentStub,
                dataStream.readNameString()!!,
                dataStream.readBoolean()
            )
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}