package se.peopleandcode.purescriptpro.formatter

import com.intellij.formatting.*
import com.intellij.lang.ASTNode
import com.intellij.lang.tree.util.children
import com.intellij.psi.TokenType.WHITE_SPACE
import com.intellij.psi.formatter.common.AbstractBlock
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.END
import se.peopleandcode.purescriptpro.gen.psi.PurescriptCaseBody
import se.peopleandcode.purescriptpro.gen.psi.PurescriptCaseBranch
import se.peopleandcode.purescriptpro.gen.psi.PurescriptDoStatement
import se.peopleandcode.purescriptpro.gen.psi.PurescriptDoStatements
import se.peopleandcode.purescriptpro.gen.psi.PurescriptExpression
import se.peopleandcode.purescriptpro.gen.psi.PurescriptQualifiedIdentifier

class PurescriptBlock(private val node: ASTNode, private val spacingBuilder: SpacingBuilder) :
    AbstractBlock(node, null, null) {

    override fun getSpacing(child1: Block?, child2: Block): Spacing? =
        spacingBuilder.getSpacing(this, child1, child2)

    override fun isLeaf(): Boolean = node.firstChildNode == null

    override fun buildChildren(): MutableList<Block> = node
        .children()
        .filter { it.elementType !in arrayOf(END, WHITE_SPACE) }
        .map { PurescriptBlock(it, spacingBuilder) }
        .toMutableList()


    override fun getIndent(): Indent? = when (node.psi) {
        is PurescriptCaseBranch,
        is PurescriptDoStatement
        -> Indent.getNormalIndent()

        else -> Indent.getNoneIndent()
    }

    /**
     * Indention level of new children, without a reformat.
     */
    override fun getChildIndent(): Indent? {
        return when (node.psi) {
            is PurescriptCaseBody,
            is PurescriptDoStatements
            -> Indent.getNormalIndent()

            else -> Indent.getNoneIndent()
        }

    }
}