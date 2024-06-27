package se.peopleandcode.purescriptpro

import com.intellij.extapi.psi.PsiFileBase
import com.intellij.openapi.fileTypes.FileType
import com.intellij.psi.FileViewProvider

class PurescriptFile(viewProvider: FileViewProvider): PsiFileBase(viewProvider, PurescriptLanguage) {
    override fun getFileType(): FileType = purescriptFileType
}