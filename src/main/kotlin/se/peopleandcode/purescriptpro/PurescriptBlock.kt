package se.peopleandcode.purescriptpro

import com.intellij.formatting.Alignment
import com.intellij.formatting.Block
import com.intellij.formatting.Spacing
import com.intellij.formatting.Wrap
import com.intellij.lang.ASTNode
import com.intellij.lang.tree.util.children
import com.intellij.psi.TokenType.WHITE_SPACE
import com.intellij.psi.formatter.common.AbstractBlock
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.END
import se.peopleandcode.purescriptpro.gen.psi.PurescriptImports

class PurescriptBlock(
    private val node: ASTNode,
    private val wrap: Wrap,
    private val alignment: Alignment,
) : AbstractBlock(node, wrap, alignment) {

    override fun getSpacing(child1: Block?, child2: Block): Spacing? {
        val first = (child1 as? PurescriptBlock)?.node?.psi
        return when (first) {
            is PurescriptImports -> {
                Spacing.createSpacing(
                    0,
                    0,
                    3,
                    false,
                    2
                )
            }

            else -> null
        }
    }

    override fun isLeaf(): Boolean {
        val psiElement = node.psi
        return when (psiElement) {
            is PurescriptFile -> false
            else -> true
        }
    }

    override fun buildChildren(): MutableList<Block> {
        val psiElement = node.psi
        return when (psiElement) {
            is PurescriptFile -> node
                .children()
                .filter { it.elementType !in arrayOf(END, WHITE_SPACE) }
                .map { PurescriptBlock(it, wrap, alignment) }
                .toMutableList()

            else -> mutableListOf()
        }
    }
}