package se.peopleandcode.purescriptpro.imports

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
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
        override fun createStub(psi: ImportItems, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(parentStub)
        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(parentStub)
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
