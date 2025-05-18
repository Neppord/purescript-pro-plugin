package se.peopleandcode.purescriptpro.imports

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.HIDING
import se.peopleandcode.purescriptpro.gen.impl.ImportItemsImpl
import se.peopleandcode.purescriptpro.gen.psi.ImportItems
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ImportItemsMixin : PurescriptStubBasedPsiElement<ImportItemsMixin.Stub>, ImportItems {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)
    class Stub(parent: StubElement<out PsiElement?>?, val isHiding: Boolean)
        : PurescriptStubElement<ImportItems>(parent, Type) {
        val values: Set<String> by lazy {
            childrenStubs
                .filterIsInstance<ValueImportMixin.Stub>()
                .map { it.identifier }
                .toSet()
        }
    }

    object Type :
        PurescriptStubElementType<Stub, ImportItemsImpl>("IMPORT_ITEMS") {
        override fun createPsi(stub: Stub) = ImportItemsImpl(stub, this)
        override fun createStub(psi: ImportItemsImpl, parent: StubElement<out PsiElement?>?): Stub =
            Stub(parent, psi.isHiding)
        override fun deserialize(data: StubInputStream, parent: StubElement<*>?): Stub =
            Stub(parent, data.readBoolean())

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeBoolean(stub.isHiding)
        }
    }

    val isHiding: Boolean get() = stub?.isHiding ?: (findChildByType<PsiElement>(HIDING) != null)
    val values: Set<String> get() = stub?.values ?: valueImportItemList.map { it.text.trim() }.toSet()
    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
