package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/expressions")
class ExpressionsTest : ParsingTestCase("expressions", "purs", PurescriptParserDefinition()) {
    fun testAccessor() = doTest(true, true)
    fun testAdo() = doTest(true, true)
    fun testBacktick() = doTest(true, true)
    fun testCase() = doTest(true, true)
    fun testIfThenElse() = doTest(true, true)
    fun testConstructor() = doTest(true, true)
    fun testDataConstructorCall() = doTest(true, true)
    fun testDataConstructorCallWithinParenthesis() = doTest(true, true)
    fun testLetIn() = doTest(true, true)
    fun testTypedDataConstructor() = doTest(true, true)
    fun testTypedInt() = doTest(true, true)
    fun testTypedIntWithinParenthesis() = doTest(true, true)
    fun testParenthesis() = doTest(true, true)
    fun testRawString() = doTest(true, true)
    fun testOperator() = doTest(true, true)
    fun testCallWithinParenthesis() = doTest(true, true)
    fun testCallWithOperator() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
