package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/layout")
class LayoutTest : ParsingTestCase("layout", "purs", PurescriptParserDefinition()) {
    fun testExports() = doTest(true, true)
    fun testExportsIndented() = doTest(true, true)
    fun testImportPrelude() = doTest(true, true)
    fun testValueDeclarationOnNewLine() = doTest(true, true)
    fun testValueDeclarationSimple() = doTest(true, true)
    fun testValueDeclarationsSimple() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
