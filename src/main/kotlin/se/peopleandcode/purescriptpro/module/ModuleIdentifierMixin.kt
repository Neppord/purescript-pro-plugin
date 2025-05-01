package se.peopleandcode.purescriptpro.module

import com.intellij.extapi.psi.StubBasedPsiElementBase
import com.intellij.lang.ASTNode
import com.intellij.openapi.util.NlsSafe
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiNamedElement
import com.intellij.psi.stubs.IStubElementType
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier

abstract class ModuleIdentifierMixin :
    StubBasedPsiElementBase<ModuleIdentifierStub>,
    ModuleIdentifier,
    PsiNamedElement
{
    constructor(stub: ModuleIdentifierStub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }

    override fun getName(): String? {
        return stub?.moduleName ?: text
    }

    override fun setName(name: @NlsSafe String): PsiElement? {
        return null
    }

    override fun getTextOffset(): Int {
        return lastChild.textOffset
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): ModuleIdentifierElementType {
            return ModuleIdentifierElementType
        }
    }
}