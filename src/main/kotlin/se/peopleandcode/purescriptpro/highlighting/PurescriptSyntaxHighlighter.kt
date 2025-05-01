package se.peopleandcode.purescriptpro.highlighting

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.psi.tree.IElementType
import com.intellij.psi.tree.TokenSet
import se.peopleandcode.purescriptpro.gen.PurescriptTokens
import se.peopleandcode.purescriptpro.parser.PurescriptLexer
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors as Default

private val declaration = TokenSet.create(
    PurescriptTokens.BACKSLASH,
    PurescriptTokens.EQUALS,
    PurescriptTokens.DOUBLE_COLON,
)

private val keywords = TokenSet.create(
    PurescriptTokens.MODULE,
    PurescriptTokens.AS,
    PurescriptTokens.CASE,
    PurescriptTokens.CLASS,
    PurescriptTokens.DATA,
    PurescriptTokens.DO,
    PurescriptTokens.ELSE,
    PurescriptTokens.FOREIGN,
    PurescriptTokens.IF,
    PurescriptTokens.IMPORT,
    PurescriptTokens.IN,
    PurescriptTokens.LET,
    PurescriptTokens.NEWTYPE,
    PurescriptTokens.OF,
    PurescriptTokens.THEN,
    PurescriptTokens.TYPE,
    PurescriptTokens.WHERE,
    PurescriptTokens.TRUE,
    PurescriptTokens.FALSE,
    PurescriptTokens.INSTANCE_,
    PurescriptTokens.DERIVE,
    PurescriptTokens.IMPORT,
    PurescriptTokens.HIDING,
    PurescriptTokens.INFIX,
    PurescriptTokens.INFIXL,
    PurescriptTokens.INFIXR,
    PurescriptTokens.FOREIGN,
    PurescriptTokens.FORALL,
    PurescriptTokens.FORALLU,
    PurescriptTokens.NOMINAL,
    PurescriptTokens.PHANTOM,
    PurescriptTokens.REPRESENTATIONAL,
    PurescriptTokens.ROLE
)

private val parentheses = TokenSet.create(
    PurescriptTokens.LEFT_PAREN,
    PurescriptTokens.RIGHT_PAREN,
)
private val braces = TokenSet.create(
    PurescriptTokens.LEFT_BRACE,
    PurescriptTokens.RIGHT_BRACE,
)
private val brackets = TokenSet.create(
    PurescriptTokens.LEFT_SQUARE,
    PurescriptTokens.RIGHT_SQUARE
)
private val operationSigns = TokenSet.create(
    PurescriptTokens.SYMBOL,
    PurescriptTokens.COLON,
    PurescriptTokens.DOUBLE_COLON,
    PurescriptTokens.EQUALS,
    PurescriptTokens.LEFT_ARROW,
    PurescriptTokens.AT,
    PurescriptTokens.LEFT_FAT_ARROW,
    PurescriptTokens.MINUS,
    PurescriptTokens.PIPE,
    PurescriptTokens.RIGHT_ARROW,
    PurescriptTokens.RIGHT_FAT_ARROW,
)

private val strings = TokenSet.create(
    PurescriptTokens.STRING,
    PurescriptTokens.RAW_STRING,
    PurescriptTokens.CHAR,
)

private val numbers = TokenSet.create(
    PurescriptTokens.NUMBER,
    PurescriptTokens.INT,
)
class PurescriptSyntaxHighlighter: SyntaxHighlighterBase() {
    override fun getHighlightingLexer(): Lexer = PurescriptLexer()

    override fun getTokenHighlights(tokenType: IElementType?): Array<TextAttributesKey> = when {
        tokenType == PurescriptTokens.LOWER -> arrayOf(Default.IDENTIFIER)
        tokenType == PurescriptTokens.UPPER -> arrayOf(Default.CLASS_NAME)
        tokenType == PurescriptTokens.DOT -> arrayOf(Default.DOT)
        tokenType == PurescriptTokens.COMMA -> arrayOf(Default.COMMA)
        keywords.contains(tokenType) -> arrayOf(Default.KEYWORD)
        declaration.contains(tokenType) -> arrayOf(Default.FUNCTION_DECLARATION)
        parentheses.contains(tokenType) -> arrayOf(Default.PARENTHESES)
        braces.contains(tokenType) -> arrayOf(Default.BRACES)
        brackets.contains(tokenType) -> arrayOf(Default.BRACKETS)
        operationSigns.contains(tokenType) -> arrayOf(Default.OPERATION_SIGN)
        strings.contains(tokenType) -> arrayOf(Default.STRING)
        numbers.contains(tokenType) -> arrayOf(Default.NUMBER)
        else -> arrayOf()
    }
}