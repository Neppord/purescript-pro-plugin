package se.peopleandcode.purescriptpro.indexes

import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndexKey
import se.peopleandcode.purescriptpro.gen.psi.ModuleReference

val moduleReferenceKey = StubIndexKey.createIndexKey<String?, ModuleReference?>("purescript.module_reference")

class ModuleReferenceIndex : StringStubIndexExtension<ModuleReference>() {
    override fun getVersion() = 0
    override fun getKey(): StubIndexKey<String?, ModuleReference?> = moduleReferenceKey
}