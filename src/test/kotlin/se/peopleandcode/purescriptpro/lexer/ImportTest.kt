package se.peopleandcode.purescriptpro.lexer

import com.intellij.testFramework.LexerTestCase
import se.peopleandcode.purescriptpro.parser.PurescriptLexer

class ImportTest : LexerTestCase() {
    override fun createLexer() = PurescriptLexer()
    override fun getDirPath() = "src/test/testData/import"
    override fun getExpectedFileExtension() = ".purs.lex.txt"

    fun testLargeForeignImport() = doFileTest("purs")
    override fun getPathToTestDataFile(extension: String): String =
        "$dirPath/${getTestName(false)}$extension"
}