package se.peopleandcode.purescriptpro.parser

import com.intellij.testFramework.ParsingTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.parser.PurescriptParserDefinition

@TestDataPath("\$CONTENT_ROOT/testData/comment")
class CommentTest : ParsingTestCase("comment", "purs", PurescriptParserDefinition()) {
    fun testNestedMultiline() = doTest(true, true)
    fun testSimpleMultiline() = doTest(true, true)
    fun testTwoMultilines() = doTest(true, true)
    fun testMultilineWithDashes() = doTest(true, true)
    override fun getTestDataPath() = "src/test/testData"
}
