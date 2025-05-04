package se.peopleandcode.purescriptpro.expressions

import com.intellij.extapi.psi.ASTWrapperPsiElement
import com.intellij.lang.ASTNode
import se.peopleandcode.purescriptpro.gen.impl.ExpressionImpl
import se.peopleandcode.purescriptpro.gen.psi.QualifiedIdentifierExpression

abstract class QualifiedIdentifierExpressionMixin(node: ASTNode) :
    ExpressionImpl(node),
    QualifiedIdentifierExpression
{
}
