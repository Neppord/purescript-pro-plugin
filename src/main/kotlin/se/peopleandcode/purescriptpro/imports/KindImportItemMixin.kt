package se.peopleandcode.purescriptpro.imports

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.gen.impl.KindImportItemImpl
import se.peopleandcode.purescriptpro.gen.psi.KindImportItem
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class KindImportItemMixin : PurescriptStubBasedPsiElement<KindImportItemMixin.Stub>, KindImportItem {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    class Stub(
        parent: StubElement<out PsiElement?>?,
        val properName: String,
    ) : PurescriptStubElement<KindImportItem>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, KindImportItem>("KIND_IMPORT_ITEM") {
        override fun createPsi(stub: Stub) = KindImportItemImpl(stub, this)
        override fun createStub(psi: KindImportItem, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(
                parentStub,
                psi.properName.text
            )

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.properName)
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
