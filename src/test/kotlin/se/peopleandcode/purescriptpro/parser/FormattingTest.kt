package se.peopleandcode.purescriptpro.parser

import com.intellij.application.options.CodeStyle
import com.intellij.openapi.command.WriteCommandAction
import com.intellij.psi.codeStyle.CodeStyleManager
import com.intellij.testFramework.LightPlatformCodeInsightTestCase
import com.intellij.testFramework.TestDataPath
import java.util.List


@TestDataPath("\$CONTENT_ROOT/testData/formatting")
class FormattingTest : LightPlatformCodeInsightTestCase() {
    fun testIdentity() {
        configureByFile("Identity.purs")
        //CodeStyle.getLanguageSettings(file).SPACE_AROUND_ASSIGNMENT_OPERATORS = true
        WriteCommandAction.writeCommandAction(project).run<RuntimeException> {
            CodeStyleManager
                .getInstance(project)
                .reformatText(file, listOf(file.textRange))
        }
        checkResultByFile("Identity.purs")
    }
    override fun getTestDataPath() = "src/test/testData/formatting/"
}
