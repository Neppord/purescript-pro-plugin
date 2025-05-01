package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/literals")
class LiteralsTest : ParsingTestCase("literals", "purs", PurescriptParserDefinition()) {
    fun testRawString() = doTest(true, true)
    fun testChar() = doTest(true, true)
    fun testLambda() = doTest(true, true)
    fun testArray() = doTest(true, true)
    fun testNumber() = doTest(true, true)
    fun testRecord() = doTest(true, true)
    fun testString() = doTest(true, true)
    fun testMultipleRawString() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
