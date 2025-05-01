package se.peopleandcode.purescriptpro.module

import com.intellij.extapi.psi.StubBasedPsiElementBase
import com.intellij.lang.ASTNode
import com.intellij.psi.PsiReference
import com.intellij.psi.PsiReferenceBase
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubIndex
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier
import se.peopleandcode.purescriptpro.gen.psi.ModuleReference

abstract class ModuleReferenceMixin : StubBasedPsiElementBase<ModuleReferenceStub>, ModuleReference {
    constructor(stub: ModuleReferenceStub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }

    override fun getReference(): PsiReference? {
        val indexKey = moduleIdentifierKey
        val moduleName = stub?.moduleName ?: text
        val scope = null
        val idFilter = null
        val requiredClass = ModuleIdentifier::class.java
        val elements = StubIndex.getElements(indexKey, moduleName, project, scope, idFilter, requiredClass)
        return elements.firstOrNull()?.let {
            PsiReferenceBase.Immediate(this, it)
        }
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): ModuleReferenceElementType {
            return ModuleReferenceElementType
        }
    }
}