package se.peopleandcode.purescriptpro.imports

import com.intellij.extapi.psi.StubBasedPsiElementBase
import com.intellij.lang.ASTNode
import com.intellij.psi.PsiReference
import com.intellij.psi.PsiReferenceBase
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubIndex
import se.peopleandcode.purescriptpro.gen.psi.ImportDecl
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier
import se.peopleandcode.purescriptpro.gen.psi.ModuleReference
import se.peopleandcode.purescriptpro.module.ModuleReferenceElementType
import se.peopleandcode.purescriptpro.module.ModuleReferenceStub
import se.peopleandcode.purescriptpro.module.moduleIdentifierKey

abstract class ImportMixin : StubBasedPsiElementBase<ImportStub>, ImportDecl {
    constructor(stub: ImportStub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): ImportElementType {
            return ImportElementType
        }
    }
}