package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/types")
class TypesTest : ParsingTestCase("types", "purs", PurescriptParserDefinition()) {
    fun testConstructorSimple() = doTest(true, true)
    fun testFunctionSimple() = doTest(true, true)
    fun testNewType() = doTest(true, true)
    fun testParenthesis() = doTest(true, true)
    fun testRow() = doTest(true, true)
    fun testRecord() = doTest(true, true)
    fun testValueWithSignature() = doTest(true, true)
    fun testTypeDeclaration() = doTest(true, true)
    fun testTypeRole() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
