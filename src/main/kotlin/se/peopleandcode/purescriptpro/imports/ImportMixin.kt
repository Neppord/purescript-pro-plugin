package se.peopleandcode.purescriptpro.imports

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import com.intellij.psi.util.childLeafs
import com.intellij.psi.util.elementType
import se.peopleandcode.purescriptpro.file.PurescriptFileStub
import se.peopleandcode.purescriptpro.gen.PurescriptTokens
import se.peopleandcode.purescriptpro.gen.impl.ImportDeclImpl
import se.peopleandcode.purescriptpro.gen.psi.ImportDecl
import se.peopleandcode.purescriptpro.indexes.Find
import se.peopleandcode.purescriptpro.indexes.importWithAliasKey
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ImportMixin : PurescriptStubBasedPsiElement<ImportMixin.Stub>, ImportDecl {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)
    class Stub(
        parent: StubElement<out PsiElement?>?,
        val moduleName: String,
        val isHiding: Boolean,
        val isExported: Boolean,
        val alias: String?,
    ) : PurescriptStubElement<ImportDecl>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ImportDecl>("IMPORT_DECL") {
        override fun createPsi(stub: Stub) = ImportDeclImpl(stub, this)
        override fun createStub(psi: ImportDecl, parent: StubElement<out PsiElement?>?): Stub {
            val fileStub = when(parent) {
                is PurescriptFileStub -> parent
                is PurescriptStubElement -> parent.fileStub
                else -> error("ValueGroupDeclaration has no parent")
            }
            val name = psi.moduleReference.text
            val alias = psi.moduleAlias?.text
            val isExported = when {
                fileStub.exportsAll -> false
                alias == null -> fileStub.moduleExports.any {it.moduleName == name}
                else -> fileStub.moduleExports.any {it.moduleName == alias}
            }
            return Stub(
                parent,
                name,
                psi.childLeafs().any { it.elementType == PurescriptTokens.HIDING },
                isExported,
                alias
            )
        }

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.moduleName)
            dataStream.writeBoolean(stub.isHiding)
            dataStream.writeBoolean(stub.isExported)
            dataStream.writeName(stub.alias)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                parentStub,
                dataStream.readNameString()!!,
                dataStream.readBoolean(),
                dataStream.readBoolean(),
                dataStream.readNameString(),
            )

        override fun indexStub(
            stub: Stub,
            sink: IndexSink
        ) {
            if (stub.alias != null) {
                sink.occurrence(importWithAliasKey, stub.alias)
            } else {
                sink.occurrence(Find.importWithoutAliasInModuleKey, stub.fileStub.moduleName)
            }
            if (stub.isExported) {
                sink.occurrence(Find.exportedImportsInModuleKey, stub.fileStub.moduleName)
            }
        }
    }

    val importedModule: String = stub?.moduleName ?: moduleReference.text

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
