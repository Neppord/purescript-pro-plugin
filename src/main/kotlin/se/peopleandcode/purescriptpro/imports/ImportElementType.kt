package se.peopleandcode.purescriptpro.imports

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import com.intellij.psi.util.childLeafs
import com.intellij.psi.util.childrenOfType
import com.intellij.psi.util.elementType
import se.peopleandcode.purescriptpro.gen.PurescriptTokens
import se.peopleandcode.purescriptpro.gen.impl.ImportDeclImpl
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType
import se.peopleandcode.purescriptpro.gen.impl.ModuleReferenceImpl
import se.peopleandcode.purescriptpro.gen.psi.ImportDecl
import se.peopleandcode.purescriptpro.gen.psi.ModuleReference
import se.peopleandcode.purescriptpro.module.ModuleReferenceStub
import se.peopleandcode.purescriptpro.module.moduleReferenceKey

object ImportElementType :
    PurescriptStubElementType<ImportStub, ImportDecl>("IMPORT_DECL") {

    override fun createPsi(stub: ImportStub) = ImportDeclImpl(stub, this)

    override fun createStub(psi: ImportDecl, parentStub: StubElement<out PsiElement?>?): ImportStub =
        ImportStub(
            parentStub,
            psi.moduleReference.text,
            psi.childLeafs().any { it.elementType == PurescriptTokens.HIDING },
            psi.moduleAlias?.text
        )

    override fun serialize(stub: ImportStub, dataStream: StubOutputStream) {
        dataStream.writeName(stub.moduleName)
        dataStream.writeBoolean(stub.isHiding)
        dataStream.writeName(stub.alias)
    }

    override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): ImportStub =
        ImportStub(
            parentStub,
            dataStream.readNameString()!!,
            dataStream.readBoolean(),
            dataStream.readNameString(),
        )

    override fun indexStub(stub: ImportStub, sink: IndexSink) {
    }

}