package se.peopleandcode.purescriptpro.indexes

import com.intellij.openapi.project.Project
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndex
import com.intellij.psi.stubs.StubIndexKey
import com.intellij.psi.stubs.StubIndexKey.createIndexKey
import se.peopleandcode.purescriptpro.gen.impl.ImportDeclImpl
import se.peopleandcode.purescriptpro.gen.psi.ImportDecl
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration

typealias ValueGroupKey = StubIndexKey<String?, ValueGroupDeclaration>
typealias ImportKey = StubIndexKey<String?, ImportDecl>

/**
 * The Finder uses indexes and stubs to traverse and find psi elements quickly
 */
class Find(val project: Project) {


    fun topLevelValuesInModule(moduleName: String) = values(topLevelValuesInModuleKey, moduleName)
    fun exportedTopLevelValuesInModule(moduleName: String) = values(exportedTopLevelValuesInModuleKey, moduleName)
    fun importedValuesInModule(moduleName: String) =
        imports(importWithoutAliasInModuleKey, moduleName)
            .filterIsInstance<ImportDeclImpl>()
            .flatMap { import ->
                exportedTopLevelValuesInModule(import.importedModule)
            }

    fun values(key: ValueGroupKey, value: String): Collection<ValueGroupDeclaration> =
        StubIndex.getElements(key, value, project, null, ValueGroupDeclaration::class.java)

    fun imports(key: ImportKey, value: String, scope: GlobalSearchScope? = null): Collection<ImportDecl> =
        StubIndex.getElements(key, value, project, scope, ImportDecl::class.java)

    abstract class ImportIndex(
        private val version: Int,
        private val key: ImportKey
    ) : StringStubIndexExtension<ImportDecl>() {
        override fun getVersion() = version
        override fun getKey(): ImportKey = key
    }

    class ImportWithoutAliasInModuleIndex : ImportIndex(0, importWithoutAliasInModuleKey)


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
        val importWithoutAliasInModuleKey: ImportKey = createIndexKey("purescript.import_without_alias_in_module")
        val topLevelValuesInModuleKey: ValueGroupKey =
            createIndexKey("purescript.top_level_values_in_module")
        val exportedTopLevelValuesInModuleKey: ValueGroupKey =
            createIndexKey("purescript.exported_top_level_values_in_module")
    }
}