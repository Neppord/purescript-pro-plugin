package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/layout")
class LayoutTest : ParsingTestCase("layout", "purs", PurescriptParserDefinition()) {
    fun testCaseOfTwoBranches() = doTest(true, true)
    fun testDoInThen() = doTest(true, true)
    fun testDoBlock() = doTest(true, true)
    fun testDoBlockNested() = doTest(true, true)
    fun testDoSingleton() = doTest(true, true)
    fun testDoSingletonBlock() = doTest(true, true)
    fun testExports() = doTest(true, true)
    fun testExportsIndented() = doTest(true, true)
    fun testImportAndValueDeclaration() = doTest(true, true)
    fun testImportPrelude() = doTest(true, true)
    fun testLetIn() = doTest(true, true)
    fun testValueDeclarationOnNewLine() = doTest(true, true)
    fun testDedentedExportItem() = doTest(true, true)
    fun testDedentedImportItem() = doTest(true, true)
    fun testValueDeclarationSimple() = doTest(true, true)
    fun testValueDeclarationsSimple() = doTest(true, true)
    fun testParenthesis() = doTest(true, true)
    fun testOperatorOnNewLine() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
