package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/module")
class ModuleTest : ParsingTestCase("module", "purs", PurescriptParserDefinition()) {
    fun testComplexName() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
