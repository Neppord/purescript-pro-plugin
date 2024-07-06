package se.peopleandcode.purescriptpro.parser

import com.intellij.lang.PsiBuilder
import com.intellij.lang.parser.GeneratedParserUtilBase
import com.intellij.openapi.util.Key
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.END

@Suppress("FunctionName")
class ParserUtil : GeneratedParserUtilBase() {

    @Suppress("UNUSED_PARAMETER")
    companion object {

        @JvmStatic
        fun equal_indent(builder: PsiBuilder, level: Int, end: Parser): Boolean = when (builder.tokenType) {
            END -> (builder.indentation == builder.blockIndentation)
                .also { end.parse(builder, level + 1) }

            else -> false
        }

        @JvmStatic
        fun larger_indent(builder: PsiBuilder, level: Int, end: Parser): Boolean = when (builder.tokenType) {
            END -> (builder.indentation > builder.blockIndentation)
                .also { end.parse(builder, level + 1) }

            else -> true
        }


        @JvmStatic
        fun block(builder: PsiBuilder, level: Int, parser: Parser): Boolean =
            when (builder.tokenType) {
                END -> with(builder) {
                    blockIndentation = indentation
                    val result = parser.parse(this, level + 1)
                    blockIndentation = blockIndentation
                    result
                }

                else -> parser.parse(builder, level + 1)
            }
    }
}

val PsiBuilder.indentation get() = (tokenText?.length ?: 1) - 1
var PsiBuilder.blockIndentation
    get() = getUserData(indentationKey) ?: 0
    set(indent) = putUserData(indentationKey, indent)
private val indentationKey = Key<Int>("indentation")