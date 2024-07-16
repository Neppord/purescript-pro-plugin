package se.peopleandcode.purescriptpro.formatter

import com.intellij.formatting.*
import se.peopleandcode.purescriptpro.PurescriptLanguage
import se.peopleandcode.purescriptpro.gen.PurescriptTokens.*

class PurescriptFormattingModelBuilder : FormattingModelBuilder {
    override fun createModel(formattingContext: FormattingContext): FormattingModel {
        val codeStyleSettings = formattingContext.codeStyleSettings
        val spacingBuilder = SpacingBuilder(codeStyleSettings, PurescriptLanguage)
        spacingBuilder.before(IMPORTS).blankLines(1)
        spacingBuilder.between(IMPORTS, DECLARATIONS).blankLines(1)
        spacingBuilder.before(DECLARATIONS)
            .parentDependentLFSpacing(0, 0, false, 1)
        spacingBuilder.between(VALUE_SIGNATURE_DECLARATION, VALUE_DECLARATION)
            .parentDependentLFSpacing(0, 0, false, 0)
        spacingBuilder.betweenInside(VALUE_DECLARATION, VALUE_DECLARATION, DECLARATIONS).blankLines(1)
        spacingBuilder.between(VALUE_DECLARATION, VALUE_SIGNATURE_DECLARATION).blankLines(1)
        spacingBuilder.between(LET, VALUE_DECLARATION).spaces(1)
        spacingBuilder.before(VALUE_DECLARATION).spaces(1, true)
        spacingBuilder.before(VALUE_SIGNATURE_DECLARATION).blankLines(1)
        return FormattingModelProvider.createFormattingModelForPsiFile(
            formattingContext.containingFile,
            PurescriptBlock(formattingContext.node, spacingBuilder),
            codeStyleSettings,
        )
    }
}