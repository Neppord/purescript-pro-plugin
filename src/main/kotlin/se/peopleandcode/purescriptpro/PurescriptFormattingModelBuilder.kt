package se.peopleandcode.purescriptpro

import com.intellij.formatting.*

class PurescriptFormattingModelBuilder : FormattingModelBuilder {
    override fun createModel(formattingContext: FormattingContext): FormattingModel {
        return FormattingModelProvider.createFormattingModelForPsiFile(
            formattingContext.containingFile,
            PurescriptBlock(
                formattingContext.node,
                Wrap.createWrap(WrapType.NONE, false),
                Alignment.createAlignment()
            ),
            formattingContext.codeStyleSettings,
        )
    }
}