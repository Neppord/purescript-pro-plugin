package se.peopleandcode.purescriptpro.formatter

import ai.grazie.nlp.utils.takeWhitespaces
import com.intellij.codeInsight.folding.CodeFoldingSettings
import com.intellij.lang.ASTNode
import com.intellij.lang.folding.FoldingBuilderEx
import com.intellij.lang.folding.FoldingDescriptor
import com.intellij.openapi.editor.Document
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.util.PsiTreeUtil
import se.peopleandcode.purescriptpro.file.PurescriptFile
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.IMPORTS
import se.peopleandcode.purescriptpro.gen.psi.PurescriptDoExpression
import se.peopleandcode.purescriptpro.gen.psi.PurescriptImports

class PurescriptFoldingBuilder : FoldingBuilderEx() {
    override fun buildFoldRegions(root: PsiElement, document: Document, quick: Boolean): Array<FoldingDescriptor> {
        if (root !is PurescriptFile) return emptyArray()
        val res = mutableListOf<FoldingDescriptor>()
        PsiTreeUtil.processElements(root) {
            when (it) {
                is PurescriptImports -> {
                    if (it.importDeclList.isNotEmpty()) {
                        val range = it.textRange
                        val start = range.startOffset + "import ".length
                        val end = range.endOffset
                        val rangeExcludingKeyword = TextRange(start, end)
                        val descriptor = FoldingDescriptor(it, rangeExcludingKeyword)
                        res.add(descriptor)
                    }
                }
                is PurescriptDoExpression -> {
                    val range = it.textRange
                    val start = range.startOffset + it.text.takeWhitespaces().length
                    val end = range.endOffset
                    val rangeExcludingKeyword = TextRange(start, end)
                    val descriptor = FoldingDescriptor(it, rangeExcludingKeyword)
                    res.add(descriptor)
                }
            }
            true
        }
        return res.toTypedArray()
    }

    override fun getPlaceholderText(node: ASTNode): String {
        return "..."
    }

    override fun isCollapsedByDefault(node: ASTNode): Boolean =
        with(CodeFoldingSettings.getInstance()) {
            when (node.elementType) {
                IMPORTS -> COLLAPSE_IMPORTS
                else -> false
            }
        }
}