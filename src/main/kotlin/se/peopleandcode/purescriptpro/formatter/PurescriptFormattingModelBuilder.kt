package se.peopleandcode.purescriptpro.formatter

import com.intellij.formatting.*

class PurescriptFormattingModelBuilder : FormattingModelBuilder {
    override fun createModel(formattingContext: FormattingContext): FormattingModel {
        val codeStyleSettings = formattingContext.codeStyleSettings
        return FormattingModelProvider.createFormattingModelForPsiFile(
            formattingContext.containingFile,
            PurescriptBlock(
                formattingContext.node
            ),
            codeStyleSettings,
        )
    }
}