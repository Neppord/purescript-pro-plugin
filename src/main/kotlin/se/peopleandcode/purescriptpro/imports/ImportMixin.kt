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
import com.intellij.psi.util.childLeafs
import com.intellij.psi.util.elementType
import se.peopleandcode.purescriptpro.gen.PurescriptTokens
import se.peopleandcode.purescriptpro.gen.impl.ImportDeclImpl
import se.peopleandcode.purescriptpro.gen.psi.ImportDecl
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ImportMixin : StubBasedPsiElementBase<ImportMixin.Stub>, ImportDecl {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }
    class Stub(
        parent: StubElement<out PsiElement?>?,
        val moduleName: String,
        val isHiding: Boolean,
        val alias: String?,
    ) : StubBase<ImportDecl>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ImportDecl>("IMPORT_DECL") {
        override fun createPsi(stub: Stub) = ImportDeclImpl(stub, this)
        override fun createStub(psi: ImportDecl, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(
                parentStub,
                psi.moduleReference.text,
                psi.childLeafs().any { it.elementType == PurescriptTokens.HIDING },
                psi.moduleAlias?.text
            )

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.moduleName)
            dataStream.writeBoolean(stub.isHiding)
            dataStream.writeName(stub.alias)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                parentStub,
                dataStream.readNameString()!!,
                dataStream.readBoolean(),
                dataStream.readNameString(),
            )
        override fun indexStub(stub: Stub, sink: IndexSink) {}
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type {
            return Type
        }
    }
}