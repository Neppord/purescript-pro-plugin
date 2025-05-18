package se.peopleandcode.purescriptpro.formatter

import com.intellij.formatting.Block
import com.intellij.formatting.Indent
import com.intellij.formatting.Spacing
import com.intellij.formatting.SpacingBuilder
import com.intellij.lang.ASTNode
import com.intellij.lang.tree.util.children
import com.intellij.psi.TokenType.WHITE_SPACE
import com.intellij.psi.formatter.common.AbstractBlock
import com.intellij.psi.util.elementType
import se.peopleandcode.purescriptpro.file.PurescriptFile
import se.peopleandcode.purescriptpro.gen.PurescriptTokens
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.IMPORT_ITEMS
import se.peopleandcode.purescriptpro.gen.psi.*

class PurescriptBlock(private val node: ASTNode, private val spacingBuilder: SpacingBuilder) :
    AbstractBlock(node, null, null) {

    override fun getSpacing(child1: Block?, child2: Block): Spacing? =
        spacingBuilder.getSpacing(this, child1, child2)

    override fun isLeaf(): Boolean = node.firstChildNode == null

    override fun buildChildren(): MutableList<Block> = node
        .children()
        .filter { it.elementType !in arrayOf(WHITE_SPACE) }
        .flatMap {
            when (it.elementType) {
                IMPORT_ITEMS -> it.children()
                else -> sequenceOf(it)
            }
        }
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
        psi is Imports -> Indent.getNoneIndent()
        psi is ImportDecl -> Indent.getNoneIndent()
        psi is Declarations -> Indent.getNoneIndent()
        psi is GuardedDecl -> Indent.getNoneIndent()
        psi is LetBinding -> Indent.getNoneIndent()
        psi.parent is Declarations -> Indent.getNoneIndent()
        psi.parent is ValueGroupDeclaration -> Indent.getNoneIndent()

        psi.parent is ImportDecl -> null
        psi.parent is GuardedDecl -> Indent.getNormalIndent()


        /*children to blocks like do, let, let-in and case should have normal indent*/
        psi.parent is LetStatement && !isLeaf -> Indent.getNormalIndent()
        psi.parent is LetExpression && !isLeaf -> Indent.getNormalIndent()
        psi.parent is CaseHead && !isLeaf -> Indent.getNormalIndent()
        psi.parent is CaseBody && !isLeaf -> Indent.getNormalIndent()
        psi.parent is CaseBranchBody && !isLeaf -> Indent.getNormalIndent()
        /* do expressions have compound statements which is just a grouping of statements
        * they should not have any indentation to them
        * */
        psi is Statement -> Indent.getNormalIndent()

        /*identifier in itself should not have indentation*/
        psi is Identifier -> Indent.getNoneIndent()

        /*no indents for expressions for now, this needs to be last since do_statement is an expression*/
        psi.parent is ExpressionStatement -> Indent.getNoneIndent()
        psi.parent is Expression -> Indent.getNoneIndent()
        else -> null
    }

    /**
     * Indention level of new children, without a reformat.
     */
    override fun getChildIndent(): Indent? {
        return when( psi ) {
            is Declarations,
            is GuardedDecl,
            is Imports,
            is PurescriptFile
            -> Indent.getNoneIndent()
            else ->Indent.getNormalIndent()
        }
    }
}