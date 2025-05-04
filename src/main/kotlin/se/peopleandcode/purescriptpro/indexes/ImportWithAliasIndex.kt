package se.peopleandcode.purescriptpro.indexes

import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndexKey
import se.peopleandcode.purescriptpro.gen.psi.ImportDecl

val importWithAliasKey = StubIndexKey.createIndexKey<String?, ImportDecl?>("purescript.module_alias")

class ImportWithAliasIndex : StringStubIndexExtension<ImportDecl>() {
    override fun getVersion() = 0
    override fun getKey(): StubIndexKey<String?, ImportDecl?> = importWithAliasKey
}