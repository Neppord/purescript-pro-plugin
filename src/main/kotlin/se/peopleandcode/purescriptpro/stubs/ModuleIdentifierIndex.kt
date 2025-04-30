package se.peopleandcode.purescriptpro.stubs

import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndexKey
import se.peopleandcode.purescriptpro.gen.psi.PurescriptModuleIdentifier

val moduleIdentifierKey = StubIndexKey.createIndexKey<String?, PurescriptModuleIdentifier?>("purescript.module_identifier")

class ModuleIdentifierIndex : StringStubIndexExtension<PurescriptModuleIdentifier>() {
    override fun getVersion() = 0
    override fun getKey(): StubIndexKey<String?, PurescriptModuleIdentifier?> = moduleIdentifierKey
}