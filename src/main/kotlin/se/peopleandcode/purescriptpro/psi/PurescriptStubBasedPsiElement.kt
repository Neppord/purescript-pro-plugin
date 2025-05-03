package se.peopleandcode.purescriptpro.psi

import com.intellij.extapi.psi.StubBasedPsiElementBase
import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.util.elementType

/**
 * Base class for all Purescript PSI elements that are based on stubs.
 * This class forwards type arguments from StubBasedPsiElementBase and provides a common toString implementation.
 */
abstract class PurescriptStubBasedPsiElement<StubT : StubElement<out PsiElement>> : StubBasedPsiElementBase<StubT> {
    constructor(stub: StubT, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }
}