package se.peopleandcode.purescriptpro.indexes

import com.intellij.openapi.project.Project
import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndex
import com.intellij.psi.stubs.StubIndexKey
import com.intellij.psi.stubs.StubIndexKey.createIndexKey
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration

typealias ValueGroupKey = StubIndexKey<String?, ValueGroupDeclaration>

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

    abstract class ValueGroupIndex(
        private val version: Int,
        private val key: ValueGroupKey
    ) : StringStubIndexExtension<ValueGroupDeclaration>() {
        override fun getVersion() = version
        override fun getKey(): ValueGroupKey = key
    }
    class TopLevelValuesInModuleIndex : ValueGroupIndex(0, topLevelValuesInModuleKey)
    class ExportedTopLevelValuesInModuleIndex : ValueGroupIndex(0, exportedTopLevelValuesInModuleKey)

    companion object {
        val topLevelValuesInModuleKey: ValueGroupKey =
            createIndexKey("purescript.top_level_values_in_module")
        val exportedTopLevelValuesInModuleKey: ValueGroupKey =
            createIndexKey("purescript.exported_top_level_values_in_module")
    }
}