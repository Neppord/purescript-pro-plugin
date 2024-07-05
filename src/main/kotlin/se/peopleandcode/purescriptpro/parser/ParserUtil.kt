package se.peopleandcode.purescriptpro.parser

import com.intellij.lang.PsiBuilder
import com.intellij.lang.parser.GeneratedParserUtilBase
import com.intellij.openapi.util.Key
import com.intellij.psi.TokenType.WHITE_SPACE
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.END

class ParserUtil : GeneratedParserUtilBase() {

    @Suppress("UNUSED_PARAMETER")
    companion object {
        @JvmStatic
        fun init(builder: PsiBuilder, level: Int): Boolean {
            builder.setTokenTypeRemapper { source, start, end, text ->
                when {
                    source == END && end - (start + 1) > getBlockIndentation(builder) -> WHITE_SPACE
                    else -> source
                }
            }
            return true
        }


        @JvmStatic
        fun sep(builder: PsiBuilder, level: Int): Boolean {
            return getIndentation(builder) == getBlockIndentation(builder)
        }


        @JvmStatic
        fun block(builder: PsiBuilder, level: Int, parser:Parser): Boolean {
            val previousIndentation = getBlockIndentation(builder)
            putBlockIndentation(builder, getIndentation(builder))
            parser.parse(builder, level + 1)
            putBlockIndentation(builder, previousIndentation)
            return true
        }

        private fun getIndentation(builder: PsiBuilder): Int = when (builder.rawLookup(-1)) {
            END -> (builder.rawTokenTypeStart(-1) + 1) - builder.currentOffset
            else -> 0
        }

        private fun getBlockIndentation(builder: PsiBuilder): Int =
            builder.getUserData(indentation) ?: 0
        private fun putBlockIndentation(builder: PsiBuilder, indent: Int) =
            builder.putUserData(indentation, indent)
        private val indentation = Key<Int>("indentation")
    }
}