package se.peopleandcode.purescriptpro.file

import com.intellij.openapi.fileTypes.LanguageFileType
import se.peopleandcode.purescriptpro.Icons
import se.peopleandcode.purescriptpro.PurescriptLanguage
import javax.swing.Icon

object PurescriptFileType: LanguageFileType(PurescriptLanguage) {
    override fun getName(): String = "Purescript file"
    override fun getDescription(): String = "Purescript file"
    override fun getDefaultExtension(): String = "purs"
    override fun getIcon(): Icon? = Icons.FILE
}