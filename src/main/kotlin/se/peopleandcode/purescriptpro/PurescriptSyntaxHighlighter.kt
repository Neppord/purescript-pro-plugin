package se.peopleandcode.purescriptpro

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.psi.tree.IElementType
import se.peopleandcode.purescriptpro.gen.PurescriptTokens
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors as Default

class PurescriptSyntaxHighlighter: SyntaxHighlighterBase() {
    override fun getHighlightingLexer(): Lexer = PurescriptLexer()

    override fun getTokenHighlights(tokenType: IElementType?): Array<TextAttributesKey> = when {
        tokenType == PurescriptTokens.LOWER -> arrayOf(Default.IDENTIFIER)
        else -> arrayOf()
    }
}