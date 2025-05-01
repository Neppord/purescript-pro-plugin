package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/class")
class ClassTest : ParsingTestCase("class", "purs", PurescriptParserDefinition()) {
    fun testClass() = doTest(true, true)
    fun testSignature() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
