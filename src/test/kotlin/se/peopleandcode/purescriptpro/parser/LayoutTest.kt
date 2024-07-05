package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/src/test/testData")
class LayoutTest : ParsingTestCase("layout", "purs", PurescriptParserDefinition()) {
    fun testValueDeclarationSimple() = doTest(true, true)
    fun testValueDeclarationsSimple() = doTest(true, true)
    fun testValueDeclarationOnNewLine() = doTest(true, true)
    fun testImportPrelude() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
