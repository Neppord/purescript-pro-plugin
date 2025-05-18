package se.peopleandcode.purescriptpro.file

import com.intellij.extapi.psi.PsiFileBase
import com.intellij.openapi.fileTypes.FileType
import com.intellij.psi.FileViewProvider
import se.peopleandcode.purescriptpro.PurescriptLanguage
import se.peopleandcode.purescriptpro.module.ModuleIdentifierMixin
import se.peopleandcode.purescriptpro.module.ModuleReferenceMixin

class PurescriptFile(viewProvider: FileViewProvider): PsiFileBase(viewProvider, PurescriptLanguage) {
    override fun getFileType(): FileType = PurescriptFileType

    val moduleName: String
        get() = when (stub ) {
            is PurescriptFileStub -> (stub as PurescriptFileStub).moduleName
            else -> children.filterIsInstance<ModuleIdentifierMixin>().first().text
        }
}