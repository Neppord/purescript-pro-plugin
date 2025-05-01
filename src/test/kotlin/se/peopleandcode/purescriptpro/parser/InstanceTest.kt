package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/instance")
class InstanceTest : ParsingTestCase("instance", "purs", PurescriptParserDefinition()) {
    fun testInstance() = doTest(true, true)
    fun testInstanceWithWhere() = doTest(true, true)
    fun testWithElse() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
