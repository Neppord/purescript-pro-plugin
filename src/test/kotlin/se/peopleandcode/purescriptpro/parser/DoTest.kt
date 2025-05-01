package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/do")
class DoTest : ParsingTestCase("do", "purs", PurescriptParserDefinition()) {
    fun testQualified() = doTest(true, true)
    fun testRecordBinder() = doTest(true, true)
    fun testTwoBindersWithApp() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
