package se.peopleandcode.purescriptpro.lexer

import com.intellij.testFramework.LexerTestCase
import se.peopleandcode.purescriptpro.parser.PurescriptLexer

class ModuleTest : LexerTestCase() {
    override fun createLexer() = PurescriptLexer()
    override fun getDirPath() = "src/test/testData/module"
    override fun getExpectedFileExtension() = ".purs.lex.txt"

    fun testComplexName() = doFileTest("purs")
    override fun getPathToTestDataFile(extension: String): String =
        "$dirPath/${getTestName(false)}$extension"
}