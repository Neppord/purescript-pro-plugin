package se.peopleandcode.purescriptpro.indexes

import com.intellij.openapi.project.Project
import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndex
import com.intellij.psi.stubs.StubIndexKey
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration

/**
 * The Finder uses indexes and stubs to traverse and find psi elements quickly
 */
class Find(val project: Project) {


    fun topLevelValuesInModule(moduleName: String): List<ValueGroupDeclaration> = StubIndex.getElements(
        topLevelValuesInModuleKey,
        moduleName,
        project,
        null,
        ValueGroupDeclaration::class.java
    ).toList()

    class TopLevelValuesInModuleIndex : StringStubIndexExtension<ValueGroupDeclaration>() {
        override fun getVersion() = 0
        override fun getKey(): StubIndexKey<String?, ValueGroupDeclaration?> =
            topLevelValuesInModuleKey
    }

    companion object {
        val topLevelValuesInModuleKey = StubIndexKey.createIndexKey<String?, ValueGroupDeclaration?>(
            "purescript.top_level_values_by_module_name"
        )
    }
}