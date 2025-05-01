package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/export")
class ExportTest : ParsingTestCase("export", "purs", PurescriptParserDefinition()) {
    fun testOperator() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
