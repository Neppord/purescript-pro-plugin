package se.peopleandcode.purescriptpro

import com.intellij.codeInsight.folding.CodeFoldingSettings
import com.intellij.lang.ASTNode
import com.intellij.lang.folding.FoldingBuilderEx
import com.intellij.lang.folding.FoldingDescriptor
import com.intellij.openapi.editor.Document
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.util.descendantsOfType
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.IMPORTS
import se.peopleandcode.purescriptpro.gen.psi.PurescriptImports

class PurescriptFoldingBuilder : FoldingBuilderEx() {
    override fun buildFoldRegions(root: PsiElement, document: Document, quick: Boolean): Array<FoldingDescriptor> {
        val imports: PurescriptImports? = root
            .descendantsOfType<PurescriptImports>()
            .firstOrNull()
        return when {
            imports == null || imports.importDeclList.isEmpty() -> emptyArray()
            else -> {
                val range = imports.textRange
                val start = range.startOffset + "import ".length
                val end = range.endOffset
                val rangeExcludingKeyword = TextRange(start, end)
                val descriptor = FoldingDescriptor(imports, rangeExcludingKeyword)
                arrayOf(descriptor)
            }
        }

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