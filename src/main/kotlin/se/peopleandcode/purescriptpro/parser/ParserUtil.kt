package se.peopleandcode.purescriptpro.parser

import com.intellij.lang.PsiBuilder
import com.intellij.lang.parser.GeneratedParserUtilBase
import com.intellij.openapi.util.Key

class ParserUtil : GeneratedParserUtilBase() {

    @Suppress("UNUSED_PARAMETER")
    companion object {
        @JvmStatic
        fun sep(builder: PsiBuilder, level: Int): Boolean {
            return getIndentation(builder) == getBlockIndentation(builder)
        }

        @JvmStatic
        fun expr_sep(builder: PsiBuilder, level: Int): Boolean {
            return getIndentation(builder) > getBlockIndentation(builder)
        }

        @JvmStatic
        fun block(builder: PsiBuilder, level: Int, parser:Parser): Boolean {
            val previousIndentation = getBlockIndentation(builder)
            putBlockIndentation(builder, getIndentation(builder))
            parser.parse(builder, level + 1)
            putBlockIndentation(builder, previousIndentation)
            return true
        }

        private fun getIndentation(builder: PsiBuilder): Int {
            val previous = builder.rawTokenTypeStart(-1)
            val current = builder.currentOffset
            val originalText = builder.originalText
            val tokenText = originalText.subSequence(previous, current)
            val indentation = tokenText.takeLastWhile { it != '\n' }.length
            return indentation
        }

        private fun getBlockIndentation(builder: PsiBuilder): Int =
            builder.getUserData(indentation) ?: 0
        private fun putBlockIndentation(builder: PsiBuilder, indent: Int) =
            builder.putUserData(indentation, indent)
        private val indentation = Key<Int>("indentation")
    }
}