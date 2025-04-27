package se.peopleandcode.purescriptpro.stubs

import com.intellij.psi.stubs.AbstractStubIndex
import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndexKey
import com.intellij.util.io.EnumeratorStringDescriptor
import se.peopleandcode.purescriptpro.gen.psi.PurescriptModuleHead

val moduleNameIndexKey = StubIndexKey.createIndexKey<String?, PurescriptModuleHead?>("purescript.ModuleNameIndex")

class ModuleNameIndex : StringStubIndexExtension<PurescriptModuleHead>() {
    override fun getVersion() = 0
    override fun getKey(): StubIndexKey<String?, PurescriptModuleHead?> = moduleNameIndexKey
}