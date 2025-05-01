package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/import")
class ImportTest : ParsingTestCase("import", "purs", PurescriptParserDefinition()) {
    fun testImportPrim() = doTest(true, true)
    fun testLargeForeignImport() = doTest(true, true)
    fun testForeignImport() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
