package se.peopleandcode.purescriptpro.parser

import com.intellij.openapi.command.WriteCommandAction
import com.intellij.psi.codeStyle.CodeStyleManager
import com.intellij.testFramework.LightPlatformCodeInsightTestCase
import com.intellij.testFramework.TestDataPath
import se.peopleandcode.purescriptpro.PurescriptLanguage


@TestDataPath("\$CONTENT_ROOT/testData/formatting")
class FormattingTest : LightPlatformCodeInsightTestCase() {
    fun testIdentity() {
        getCurrentCodeStyleSettings().indentOptions!!.CONTINUATION_INDENT_SIZE = 4
        getLanguageSettings(PurescriptLanguage).indentOptions!!.CONTINUATION_INDENT_SIZE = 4
        configureByFile("Identity.purs")
        WriteCommandAction.writeCommandAction(project).run<RuntimeException> {
            CodeStyleManager
                .getInstance(project)
                .reformatText(file, listOf(file.textRange))
        }
        checkResultByFile("Identity.purs")
    }
    override fun getTestDataPath() = "src/test/testData/formatting/"
}
