package se.peopleandcode.purescriptpro

import com.intellij.lexer.FlexAdapter
import se.peopleandcode.purescriptpro.gen._PurescriptLexer

class PurescriptLexer: FlexAdapter(_PurescriptLexer()) {
    private val purescriptLexer = flex as _PurescriptLexer
    private var columns: ShortArray = ShortArray(256)
    private var tokenIndex = 0
    fun getColumn(tokenIndex: Int):Int = columns[tokenIndex].toInt()

    override fun start(buffer: CharSequence, startOffset: Int, endOffset: Int, initialState: Int) {
        tokenIndex = 0
        super.start(buffer, startOffset, endOffset, initialState)
    }

    override fun advance() {
        super.advance()
        if (tokenIndex >= columns.size) {
            columns = columns.copyOf(columns.size * 2)
        }
        columns[tokenIndex] = purescriptLexer.column.toShort()
        tokenIndex += 1
    }
}