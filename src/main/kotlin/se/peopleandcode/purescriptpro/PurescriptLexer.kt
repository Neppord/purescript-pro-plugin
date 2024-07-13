package se.peopleandcode.purescriptpro

import com.intellij.lexer.FlexAdapter
import se.peopleandcode.purescriptpro.gen._PurescriptLexer
import kotlin.math.max

class PurescriptLexer: FlexAdapter(_PurescriptLexer()) {
    private val purescriptLexer = flex as _PurescriptLexer
    private var columns: IntArray? = null
    fun getColumn(tokenIndex: Int) = columns!![tokenIndex]
    var rawTokenIndex = 0
    override fun advance() {
        if (columns == null) {
            columns = IntArray(max(10, (this.bufferEnd / 5)))
        }
        super.advance()
        if (rawTokenIndex >= columns!!.size) {
            columns = columns!!.copyOf(columns!!.size*2)
        }
        columns!![rawTokenIndex] = purescriptLexer.column
        rawTokenIndex++
    }
}