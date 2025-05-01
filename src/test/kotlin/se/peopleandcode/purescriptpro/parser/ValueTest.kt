package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("/testData/value")
class ValueTest : ParsingTestCase("value", "purs", PurescriptParserDefinition()) {
    fun testGuarded() = doTest(true, true)
    fun testGuarded2() = doTest(true, true)
    fun testMultiple() = doTest(true, true)
    fun testWithLargeWhere() = doTest(true, true)
    fun testSignature() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
