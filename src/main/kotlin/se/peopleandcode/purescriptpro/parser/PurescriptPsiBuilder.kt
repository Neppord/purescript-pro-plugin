package se.peopleandcode.purescriptpro.parser

import com.intellij.lang.PsiBuilder
import com.intellij.lang.PsiParser
import com.intellij.lang.parser.GeneratedParserUtilBase.Builder
import com.intellij.lang.parser.GeneratedParserUtilBase.ErrorState

class PurescriptPsiBuilder(
    builder: PsiBuilder,
    state: ErrorState,
    parser: PsiParser
) : Builder(builder, state, parser) {
    var offside: Int = -1
    var currentName: String = ""
}