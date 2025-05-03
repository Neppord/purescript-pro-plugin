package se.peopleandcode.purescriptpro.imports

import com.intellij.extapi.psi.StubBasedPsiElementBase
import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import com.intellij.psi.util.elementType
import se.peopleandcode.purescriptpro.gen.PurescriptTokens
import se.peopleandcode.purescriptpro.gen.psi.TypeSymbolImportItem
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class TypeSymbolImportItemMixin : StubBasedPsiElementBase<TypeSymbolImportItemMixin.Stub>, TypeSymbolImportItem {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }

    override fun getSymbol(): PsiElement? {
        return findChildByType(PurescriptTokens.SYMBOL)
    }

    class Stub(
        parent: StubElement<out PsiElement?>?,
        val symbol: String,
    ) : StubBase<TypeSymbolImportItem>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, TypeSymbolImportItem>("TYPE_SYMBOL_IMPORT_ITEM") {
        override fun createPsi(stub: Stub): TypeSymbolImportItem {
            // This will be implemented by the parser generator
            throw UnsupportedOperationException("This method should be overridden by the parser generator")
        }

        override fun createStub(psi: TypeSymbolImportItem, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(
                parentStub,
                psi.symbol?.text ?: ""
            )

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.symbol)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                parentStub,
                dataStream.readNameString() ?: ""
            )
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
