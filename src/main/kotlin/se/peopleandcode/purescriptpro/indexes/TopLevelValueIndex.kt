package se.peopleandcode.purescriptpro.indexes

import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndexKey
import se.peopleandcode.purescriptpro.gen.psi.ImportDecl
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration

val topLevelValueKey = StubIndexKey.createIndexKey<String?, ValueGroupDeclaration?>("purescript.top_level_value")

class TopLevelValueIndex : StringStubIndexExtension<ValueGroupDeclaration>() {
    override fun getVersion() = 0
    override fun getKey(): StubIndexKey<String?, ValueGroupDeclaration?> = topLevelValueKey
}