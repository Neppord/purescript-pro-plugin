package se.peopleandcode.purescriptpro.formatter

import com.intellij.formatting.Block
import com.intellij.formatting.Indent
import com.intellij.formatting.Spacing
import com.intellij.formatting.SpacingBuilder
import com.intellij.lang.ASTNode
import com.intellij.lang.tree.util.children
import com.intellij.psi.TokenType.WHITE_SPACE
import com.intellij.psi.formatter.common.AbstractBlock
import se.peopleandcode.purescriptpro.gen.psi.*

class PurescriptBlock(private val node: ASTNode, private val spacingBuilder: SpacingBuilder) :
    AbstractBlock(node, null, null) {

    override fun getSpacing(child1: Block?, child2: Block): Spacing? =
        spacingBuilder.getSpacing(this, child1, child2)

    override fun isLeaf(): Boolean = node.firstChildNode == null

    override fun buildChildren(): MutableList<Block> = node
        .children()
        .filter { it.elementType !in arrayOf(WHITE_SPACE) }
        .map { PurescriptBlock(it, spacingBuilder) }
        .toMutableList()


    override fun getIndent(): Indent? = when (node.psi) {
        is PurescriptCaseBranch -> Indent.getNormalIndent()
        is PurescriptLetStatement,
        is PurescriptExpressionStatement
        -> Indent.getNormalIndent()

        is PurescriptCallExpression -> Indent.getNoneIndent()
        is PurescriptExpression -> when (node.psi.parent) {
            is PurescriptExpressionStatement -> Indent.getNoneIndent()
            else -> Indent.getContinuationWithoutFirstIndent()
        }

        is PurescriptValueDeclaration -> when (node.psi.parent) {
            is PurescriptLetStatement -> Indent.getNormalIndent()
            else -> Indent.getNoneIndent()
        }

        else -> Indent.getNoneIndent()
    }

    /**
     * Indention level of new children, without a reformat.
     */
    override fun getChildIndent(): Indent? {
        return when (node.psi) {
            is PurescriptCaseBody,
            is PurescriptDoBlock,
            is PurescriptExpression
            -> Indent.getNoneIndent()

            else -> Indent.getNoneIndent()
        }

    }
}