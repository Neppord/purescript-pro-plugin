package se.peopleandcode.purescriptpro.indexes

import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndexKey
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier

val moduleIdentifierKey = StubIndexKey.createIndexKey<String?, ModuleIdentifier?>("purescript.module_identifier")

class ModuleIdentifierIndex : StringStubIndexExtension<ModuleIdentifier>() {
    override fun getVersion() = 0
    override fun getKey(): StubIndexKey<String?, ModuleIdentifier?> = moduleIdentifierKey
}