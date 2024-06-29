package se.peopleandcode.purescriptpro

import com.intellij.openapi.fileTypes.LanguageFileType
import javax.swing.Icon

class PurescriptFileType: LanguageFileType(PurescriptLanguage) {
    override fun getName(): String = "Purescript"
    override fun getDescription(): String = "Purescript file"
    override fun getDefaultExtension(): String = "purs"
    override fun getIcon(): Icon? = Icons.FILE
}

val purescriptFileType = PurescriptFileType()