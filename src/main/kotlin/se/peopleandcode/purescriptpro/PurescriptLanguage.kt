package se.peopleandcode.purescriptpro

import com.intellij.lang.Language

object PurescriptLanguage: Language("Purescript") {
    override fun getDisplayName(): String = "Purescript"
    private fun readResolve(): Any = PurescriptLanguage
}