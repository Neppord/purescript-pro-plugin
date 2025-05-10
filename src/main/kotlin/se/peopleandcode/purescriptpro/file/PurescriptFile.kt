package se.peopleandcode.purescriptpro.file

import com.intellij.extapi.psi.PsiFileBase
import com.intellij.openapi.fileTypes.FileType
import com.intellij.psi.FileViewProvider
import se.peopleandcode.purescriptpro.PurescriptLanguage

class PurescriptFile(viewProvider: FileViewProvider): PsiFileBase(viewProvider, PurescriptLanguage) {
    override fun getFileType(): FileType = PurescriptFileType
}