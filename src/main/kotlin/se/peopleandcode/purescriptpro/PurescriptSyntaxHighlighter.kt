package se.peopleandcode.purescriptpro

import com.intellij.lexer.Lexer
import com.intellij.openapi.editor.colors.TextAttributesKey
import com.intellij.openapi.fileTypes.SyntaxHighlighterBase
import com.intellij.psi.tree.IElementType
import com.intellij.psi.tree.TokenSet
import se.peopleandcode.purescriptpro.gen.PurescriptTokens
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors as Default

private val declaration = TokenSet.create(
    PurescriptTokens.TOKEN_BACKSLASH,
    PurescriptTokens.TOKEN_EQUALS,
    PurescriptTokens.TOKEN_DOUBLE_COLON,
)

private val keywords = TokenSet.create(
    PurescriptTokens.TOKEN_LOWER_MODULE,
    PurescriptTokens.TOKEN_LOWER_AS,
    PurescriptTokens.TOKEN_LOWER_CASE,
    PurescriptTokens.TOKEN_LOWER_CLASS,
    PurescriptTokens.TOKEN_LOWER_DATA,
    PurescriptTokens.TOKEN_LOWER_DO,
    PurescriptTokens.TOKEN_LOWER_ELSE,
    PurescriptTokens.TOKEN_LOWER_FOREIGN,
    PurescriptTokens.TOKEN_LOWER_IF,
    PurescriptTokens.TOKEN_LOWER_IMPORT,
    PurescriptTokens.TOKEN_LOWER_IN,
    PurescriptTokens.TOKEN_LOWER_LET,
    PurescriptTokens.TOKEN_LOWER_NEWTYPE,
    PurescriptTokens.TOKEN_LOWER_OF,
    PurescriptTokens.TOKEN_LOWER_THEN,
    PurescriptTokens.TOKEN_LOWER_TYPE,
    PurescriptTokens.TOKEN_LOWER_WHERE,
    PurescriptTokens.TOKEN_LOWER_TRUE,
    PurescriptTokens.TOKEN_LOWER_FALSE,
    PurescriptTokens.TOKEN_LOWER_INSTANCE,
    PurescriptTokens.TOKEN_LOWER_DERIVE,
    PurescriptTokens.TOKEN_LOWER_IMPORT,
    PurescriptTokens.TOKEN_LOWER_HIDING,
    PurescriptTokens.TOKEN_LOWER_INFIX,
    PurescriptTokens.TOKEN_LOWER_INFIXL,
    PurescriptTokens.TOKEN_LOWER_INFIXR,
    PurescriptTokens.TOKEN_LOWER_FOREIGN,
    PurescriptTokens.TOKEN_FORALL,
    PurescriptTokens.TOKEN_FORALLU,
    PurescriptTokens.TOKEN_LOWER_NOMINAL,
    PurescriptTokens.TOKEN_LOWER_PHANTOM,
    PurescriptTokens.TOKEN_LOWER_REPRESENTATIONAL,
    PurescriptTokens.TOKEN_LOWER_ROLE
)

private val parentheses = TokenSet.create(
    PurescriptTokens.TOKEN_LEFT_PAREN,
    PurescriptTokens.TOKEN_RIGHT_PAREN,
)
private val braces = TokenSet.create(
    PurescriptTokens.TOKEN_LEFT_BRACE,
    PurescriptTokens.TOKEN_RIGHT_BRACE,
)
private val brackets = TokenSet.create(
    PurescriptTokens.TOKEN_LEFT_SQUARE,
    PurescriptTokens.TOKEN_RIGHT_SQUARE
)
private val operationSigns = TokenSet.create(
    PurescriptTokens.QUAL_SYMBOL,
    PurescriptTokens.SYMBOL,
    PurescriptTokens.TOKEN_COLON,
    PurescriptTokens.TOKEN_DOUBLE_COLON,
    PurescriptTokens.TOKEN_EQUALS,
    PurescriptTokens.TOKEN_LEFT_ARROW,
    PurescriptTokens.TOKEN_OPERATOR_AT,
    PurescriptTokens.TOKEN_OPERATOR_LEFT_FAT_ARROW,
    PurescriptTokens.TOKEN_OPERATOR_MINUS,
    PurescriptTokens.TOKEN_PIPE,
    PurescriptTokens.TOKEN_RIGHT_ARROW,
    PurescriptTokens.TOKEN_RIGHT_FAT_ARROW,
)

private val strings = TokenSet.create(
    PurescriptTokens.LIT_STRING,
    PurescriptTokens.LIT_RAW_STRING,
    PurescriptTokens.LIT_CHAR,
)

private val numbers = TokenSet.create(
    PurescriptTokens.LIT_NUMBER,
    PurescriptTokens.LIT_INT,
)
class PurescriptSyntaxHighlighter: SyntaxHighlighterBase() {
    override fun getHighlightingLexer(): Lexer = PurescriptLexer()

    override fun getTokenHighlights(tokenType: IElementType?): Array<TextAttributesKey> = when {
        tokenType == PurescriptTokens.LOWER -> arrayOf(Default.IDENTIFIER)
        tokenType == PurescriptTokens.QUAL_LOWER -> arrayOf(Default.IDENTIFIER)
        tokenType == PurescriptTokens.QUAL_LOWER -> arrayOf(Default.CLASS_NAME)
        tokenType == PurescriptTokens.TOKEN_DOT -> arrayOf(Default.DOT)
        tokenType == PurescriptTokens.TOKEN_COMMA -> arrayOf(Default.COMMA)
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