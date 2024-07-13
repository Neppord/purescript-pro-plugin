package se.peopleandcode.purescriptpro

import com.intellij.lexer.FlexAdapter
import kotlinx.datetime.UtcOffset
import se.peopleandcode.purescriptpro.gen._PurescriptLexer
import kotlin.math.max

class PurescriptLexer: FlexAdapter(_PurescriptLexer()) {
    private val purescriptLexer = flex as _PurescriptLexer
    private var columns: ByteArray? = ByteArray(256)
    fun getColumn(offset: Int):Byte = columns!![offset]

    override fun start(buffer: CharSequence, startOffset: Int, endOffset: Int, initialState: Int) {
        while (endOffset >= columns!!.size) {
            columns = columns!!.copyOf(columns!!.size*2)
        }
        super.start(buffer, startOffset, endOffset, initialState)
    }

    override fun advance() {
        super.advance()
        val offset = currentPosition.offset
        columns!![offset] = purescriptLexer.column.toByte()
    }
}