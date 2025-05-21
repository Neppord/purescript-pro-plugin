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
import se.peopleandcode.purescriptpro.gen.psi.QualifiedProperNameExpression
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.indexes.importWithAliasKey
import se.peopleandcode.purescriptpro.indexes.topLevelValueKey

abstract class QualifiedProperNameExpressionMixin(node: ASTNode) :
    ExpressionImpl(node),
    QualifiedProperNameExpression
{

}
