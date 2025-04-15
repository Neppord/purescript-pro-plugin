package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/expressions")
class ExpressionsTest : ParsingTestCase("expressions", "purs", PurescriptParserDefinition()) {
    fun testAccessor() = doTest(true, true)
    fun testConstructor() = doTest(true, true)
    fun testParenthesis() = doTest(true, true)
    fun testOperator() = doTest(true, true)
    fun testCallWithinParenthesis() = doTest(true, true)
    fun testCallWithOperator() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
