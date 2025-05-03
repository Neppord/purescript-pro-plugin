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
import se.peopleandcode.purescriptpro.gen.impl.ValueImportItemImpl
import se.peopleandcode.purescriptpro.gen.psi.ValueImportItem
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ValueImportItemMixin : StubBasedPsiElementBase<ValueImportItemMixin.Stub>, ValueImportItem {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }

    class Stub(
        parent: StubElement<out PsiElement?>?,
        val identifier: String,
    ) : StubBase<ValueImportItem>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ValueImportItem>("VALUE_IMPORT_ITEM") {
        override fun createPsi(stub: Stub) = ValueImportItemImpl(stub, this)
        override fun createStub(psi: ValueImportItem, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(
                parentStub,
                psi.identifier.text
            )

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.identifier)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                parentStub,
                dataStream.readNameString()!!
            )
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}