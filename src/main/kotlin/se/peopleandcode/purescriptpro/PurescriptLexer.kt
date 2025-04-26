package se.peopleandcode.purescriptpro

import com.intellij.lexer.FlexAdapter
import kotlinx.datetime.UtcOffset
import se.peopleandcode.purescriptpro.gen._PurescriptLexer
import kotlin.math.max

class PurescriptLexer: FlexAdapter(_PurescriptLexer()) {
    private val purescriptLexer = flex as _PurescriptLexer
    private var columns: ShortArray = ShortArray(256)
    fun getColumn(offset: Int):Int = columns[offset].toInt()

    override fun start(buffer: CharSequence, startOffset: Int, endOffset: Int, initialState: Int) {
        val size = endOffset + 1
        columns = if (size >= columns.size) columns.copyOf(size) else columns
        super.start(buffer, startOffset, endOffset, initialState)
    }

    override fun advance() {
        super.advance()
        val offset = currentPosition.offset
        val column = purescriptLexer.column
        assert(offset < columns.size)
        val shortColumn = column.toShort()
        assert(shortColumn.toInt() == column)
        columns[offset] = shortColumn
    }
}