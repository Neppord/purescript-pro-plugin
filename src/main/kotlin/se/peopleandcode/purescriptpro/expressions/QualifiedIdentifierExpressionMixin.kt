package se.peopleandcode.purescriptpro.expressions

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiFile
import com.intellij.psi.PsiReference
import com.intellij.psi.PsiReferenceBase
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.psi.stubs.StubIndex
import se.peopleandcode.purescriptpro.gen.impl.ExpressionImpl
import se.peopleandcode.purescriptpro.gen.psi.ImportDecl
import se.peopleandcode.purescriptpro.gen.psi.QualifiedIdentifierExpression
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.indexes.importWithAliasKey
import se.peopleandcode.purescriptpro.indexes.topLevelValueKey

abstract class QualifiedIdentifierExpressionMixin(node: ASTNode) :
    ExpressionImpl(node),
    QualifiedIdentifierExpression
{
    override fun getReference(): PsiReference? {
        return when(qualification) {
            null -> LocalIdentifierReference(this)
            else -> {
                val scope = GlobalSearchScope.fileScope(containingFile)
                val imports = StubIndex.getElements(
                    importWithAliasKey,
                    qualification!!.text.removeSuffix("."),
                    project,
                    scope,
                    ImportDecl::class.java
                )
                for (import in imports) {
                    val importedModule = import.moduleReference.reference?.resolve()
                    if (importedModule == null) continue
                    return referenceFromFile(importedModule.containingFile)
                }
                null
            }
        }
    }


    private fun getUnqualifiedReference(): PsiReferenceBase.Immediate<QualifiedIdentifierExpressionMixin>? {
        return referenceFromFile(this.containingFile)
    }

    private fun referenceFromFile(psiFile: PsiFile): PsiReferenceBase.Immediate<QualifiedIdentifierExpressionMixin>? {
        val scope = GlobalSearchScope.fileScope(psiFile)
        val localTopLevel = StubIndex.getElements(
            topLevelValueKey,
            identifier.text,
            project,
            scope,
            ValueGroupDeclaration::class.java
        ).firstOrNull()
        if (localTopLevel != null) {
            return PsiReferenceBase.Immediate(this, localTopLevel)
        } else {
            return null
        }
    }
}
