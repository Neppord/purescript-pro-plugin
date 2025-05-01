package se.peopleandcode.purescriptpro.stubs

import com.intellij.extapi.psi.StubBasedPsiElementBase
import com.intellij.lang.ASTNode
import com.intellij.psi.stubs.IStubElementType
import se.peopleandcode.purescriptpro.gen.psi.ModuleReference

abstract class ModuleReferenceMixin : StubBasedPsiElementBase<ModuleReferenceStub>, ModuleReference {
    constructor(stub: ModuleReferenceStub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): ModuleReferenceElementType {
            return ModuleReferenceElementType
        }
    }
}