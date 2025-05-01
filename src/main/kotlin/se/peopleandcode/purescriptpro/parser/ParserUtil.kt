package se.peopleandcode.purescriptpro.parser

import com.intellij.lang.PsiBuilder
import com.intellij.lang.impl.PsiBuilderAdapter
import com.intellij.lang.impl.PsiBuilderImpl
import se.peopleandcode.purescriptpro.parser.PurescriptLexer

@Suppress("FunctionName", "UNUSED_PARAMETER")
object ParserUtil : PurescriptPsiBuilderInjector() {

    @JvmStatic
    fun check_offside(builder: PsiBuilder, level: Int): Boolean = when (builder) {
        is PurescriptPsiBuilder -> builder.offside < builder.column
        else -> error("Unknown PSI builder type `${builder::class.java}`")
    }

    @JvmStatic
    fun set_offside(builder: PsiBuilder, level: Int, block: Parser): Boolean = when (builder) {
        is PurescriptPsiBuilder -> {
            val mem = builder.offside
            builder.offside = builder.column
            block.parse(builder, level).also {
                builder.offside = mem
            }
        }

        else -> error("Unknown PSI builder type `${builder::class.java}`")
    }

    @JvmStatic
    fun set_name(builder: PsiBuilder, level: Int, block: Parser): Boolean = when (builder) {
        is PurescriptPsiBuilder -> {
            val mem = builder.currentName
            builder.currentName = builder.tokenText ?: ""
            block.parse(builder, level).also {
                builder.currentName = mem
            }
        }
        else -> error("Unknown PSI builder type `${builder::class.java}`")
    }


    @JvmStatic
    fun check_name(builder: PsiBuilder, level: Int): Boolean = when (builder) {
        is PurescriptPsiBuilder -> builder.currentName == builder.tokenText
        else -> error("Unknown PSI builder type `${builder::class.java}`")
    }

    @JvmStatic
    fun ignore_offside(builder: PsiBuilder, level: Int, block: Parser): Boolean = when (builder) {
        is PurescriptPsiBuilder -> {
            val mem = builder.offside
            builder.offside = -1
            block.parse(builder, level).also {
                builder.offside = mem
            }
        }

        else -> error("Unknown PSI builder type `${builder::class.java}`")
    }

    @JvmStatic
    fun on_offside(builder: PsiBuilder, level: Int): Boolean = when (builder) {
        is PurescriptPsiBuilder ->
            builder.offside == builder.column

        else -> error("Unknown PSI builder type `${builder::class.java}`")
    }

    @JvmStatic
    fun block(builder: PsiBuilder, level: Int, block: Parser): Boolean = set_offside(builder, level + 1) { builder, level ->
        val result = on_offside(builder, level + 1) && block.parse(builder, level)
        while (on_offside(builder, level + 1) && block.parse(builder, level)) {continue}
        result
    }
}


@Suppress("RecursivePropertyAccessor")
val PsiBuilder.column: Int
    get() = when (this) {
        is PsiBuilderAdapter -> this.delegate.column
        is PsiBuilderImpl -> {
            tokenType
            (this.lexer as PurescriptLexer).getColumn(this.currentOffset)
        }

        else -> kotlin.error("cant get column from builder of type ${this::class.java}")
    }