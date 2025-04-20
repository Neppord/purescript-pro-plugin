package se.peopleandcode.purescriptpro.formatter

import com.intellij.formatting.Block
import com.intellij.formatting.Indent
import com.intellij.formatting.Spacing
import com.intellij.formatting.SpacingBuilder
import com.intellij.lang.ASTNode
import com.intellij.lang.tree.util.children
import com.intellij.psi.TokenType.WHITE_SPACE
import com.intellij.psi.formatter.common.AbstractBlock
import com.intellij.psi.util.parents
import se.peopleandcode.purescriptpro.PurescriptFile
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.LOWER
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


    private val psi = node.psi

    /**
     *
     * -- imports section should have no indent
     * -- import_decl in imports should have no indent
     * import Prelude
     * -- declarations section should have no indent
     * -- declaration in declarations should have no indent
     * x = do
     *      let y = 1
     *      let
     *          z = 1
     *          u = 1
     *      i = [1]
     *      [y]
     */
    override fun getIndent(): Indent? = when {
        psi is PurescriptDeclarations -> Indent.getNoneIndent()
        psi is PurescriptGuardedDecl -> Indent.getNoneIndent()
        psi is PurescriptImports -> Indent.getNoneIndent()
        psi is PurescriptModuleHead -> Indent.getNoneIndent()
        psi is PurescriptModuleBody -> Indent.getNoneIndent()
        psi is PurescriptLetBinding -> Indent.getNoneIndent()
        psi.parent is PurescriptDeclarations -> Indent.getNoneIndent()
        psi.parent is PurescriptImports -> Indent.getNoneIndent()
        psi.parent is PurescriptGuardedDecl -> Indent.getNormalIndent()

        psi is PurescriptImportItemList -> Indent.getNoneIndent()
        psi.parent is PurescriptImportItemList -> Indent.getNormalIndent()


        /*children to blocks like do, let, let-in and case should have normal indent*/
        psi.parent is PurescriptLetStatement && !isLeaf -> Indent.getNormalIndent()
        psi.parent is PurescriptLetExpression && !isLeaf -> Indent.getNormalIndent()
        psi.parent is PurescriptCaseHead && !isLeaf -> Indent.getNormalIndent()
        psi.parent is PurescriptCaseBody && !isLeaf -> Indent.getNormalIndent()
        psi.parent is PurescriptCaseBranchBody && !isLeaf -> Indent.getNormalIndent()
        /* do expressions have compound statements which is just a grouping of statements
        * they should not have any indentation to them
        * */
        psi is PurescriptCompoundStatement -> Indent.getNoneIndent()
        psi is PurescriptStatement -> Indent.getNormalIndent()

        /*identifier in itself should not have indentation*/
        psi is PurescriptIdentifier -> Indent.getNoneIndent()

        /*no indents for expressions for now, this needs to be last since do_statement is an expression*/
        psi.parent is PurescriptExpressionStatement -> Indent.getNoneIndent()
        psi.parent is PurescriptExpression -> Indent.getNoneIndent()
        else -> null
    }

    /**
     * Indention level of new children, without a reformat.
     */
    override fun getChildIndent(): Indent? {
        return when( psi ) {
            is PurescriptModuleHead,
            is PurescriptModuleBody,
            is PurescriptDeclarations,
            is PurescriptGuardedDecl,

            is PurescriptImports,
            is PurescriptFile
            -> Indent.getNoneIndent()
            else ->Indent.getNormalIndent()
        }
    }
}