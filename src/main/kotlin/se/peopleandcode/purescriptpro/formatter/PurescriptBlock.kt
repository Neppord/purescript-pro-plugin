package se.peopleandcode.purescriptpro.formatter

import com.intellij.formatting.Block
import com.intellij.formatting.Indent
import com.intellij.formatting.Spacing
import com.intellij.lang.ASTNode
import com.intellij.lang.tree.util.children
import com.intellij.psi.TokenType.WHITE_SPACE
import com.intellij.psi.formatter.common.AbstractBlock
import se.peopleandcode.purescriptpro.PurescriptFile
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.END
import se.peopleandcode.purescriptpro.gen.psi.PurescriptDeclarations
import se.peopleandcode.purescriptpro.gen.psi.PurescriptDoStatement
import se.peopleandcode.purescriptpro.gen.psi.PurescriptExpression
import se.peopleandcode.purescriptpro.gen.psi.PurescriptImports
import se.peopleandcode.purescriptpro.gen.psi.PurescriptValueDeclaration

class PurescriptBlock(private val node: ASTNode) :
    AbstractBlock(node, null, null) {

    override fun getSpacing(child1: Block?, child2: Block): Spacing? {
        val first = (child1 as? PurescriptBlock)?.node?.psi
        val second = (child2 as? PurescriptBlock)?.node?.psi
        return when {
            first is PurescriptImports && second is PurescriptDeclarations ->
                Spacing.createSpacing(0, 0, 3, false, 2)

            second is PurescriptImports ->
                Spacing.createSpacing(0, 0, 1, false, 1)

            else -> null
        }
    }

    override fun isLeaf(): Boolean {
        val psiElement = node.psi
        return when (psiElement) {
            is PurescriptFile, is PurescriptDeclarations -> false
            else -> true
        }
    }

    override fun buildChildren(): MutableList<Block> = when (val psi = node.psi) {
        is PurescriptFile, is PurescriptDeclarations -> node
            .children()
            .filter { it.elementType !in arrayOf(END, WHITE_SPACE) }
            .map { PurescriptBlock(it) }
            .toMutableList()

        is PurescriptValueDeclaration -> node
            .children()
            .filter { it.elementType !in arrayOf(END, WHITE_SPACE) }
            .map { PurescriptBlock(it) }
            .toMutableList()

        else -> mutableListOf()
    }

    override fun getIndent(): Indent? {
        return when (node.psi) {
            is PurescriptDoStatement, is PurescriptExpression -> Indent.getNormalIndent()
            else -> Indent.getNoneIndent()
        }
    }
}