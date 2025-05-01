package se.peopleandcode.purescriptpro.lexer

import com.intellij.testFramework.LexerTestCase
import se.peopleandcode.purescriptpro.parser.PurescriptLexer

class CommentTest : LexerTestCase() {
    override fun createLexer() = PurescriptLexer()
    override fun getDirPath() = "src/test/testData/comment"
    override fun getExpectedFileExtension() = ".purs.lex.txt"

    fun testNestedMultiline() = doFileTest("purs")
    fun testSimpleMultiline() = doFileTest("purs")
    fun testTwoMultilines() = doFileTest("purs")
    fun testMultilineWithDashes() = doFileTest("purs")
    override fun getPathToTestDataFile(extension: String): String =
        "$dirPath/${getTestName(false)}$extension"
}