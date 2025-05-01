package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/data")
class DataTest : ParsingTestCase("data", "purs", PurescriptParserDefinition()) {
    fun testBeforeValue() = doTest(true, true)
    fun testKind() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
