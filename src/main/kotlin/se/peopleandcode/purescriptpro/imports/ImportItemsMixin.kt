package se.peopleandcode.purescriptpro.imports

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.util.childLeafs
import se.peopleandcode.purescriptpro.gen.impl.ImportItemsImpl
import se.peopleandcode.purescriptpro.gen.psi.ImportItems
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ImportItemsMixin : PurescriptStubBasedPsiElement<ImportItemsMixin.Stub>, ImportItems {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)
    class Stub(parent: StubElement<out PsiElement?>?)
        : PurescriptStubElement<ImportItems>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ImportItems>("IMPORT_ITEMS") {
        override fun createPsi(stub: Stub) = ImportItemsImpl(stub, this)
        override fun createStub(psi: ImportItems, parent: StubElement<out PsiElement?>?): Stub = Stub(parent)
        override fun deserialize(data: StubInputStream, parent: StubElement<*>?): Stub = Stub(parent)
    }

    val isHiding: Boolean get() = childLeafs().any { it.text == "hiding" }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
