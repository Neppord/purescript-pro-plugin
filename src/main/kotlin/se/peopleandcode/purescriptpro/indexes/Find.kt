package se.peopleandcode.purescriptpro.indexes

import com.intellij.openapi.project.Project
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.psi.stubs.StringStubIndexExtension
import com.intellij.psi.stubs.StubIndex
import com.intellij.psi.stubs.StubIndexKey
import com.intellij.psi.stubs.StubIndexKey.createIndexKey
import se.peopleandcode.purescriptpro.gen.impl.ImportDeclImpl
import se.peopleandcode.purescriptpro.gen.impl.ValueGroupDeclarationImpl
import se.peopleandcode.purescriptpro.imports.ImportItemsMixin

typealias ValueGroupKey = StubIndexKey<String?, ValueGroupDeclarationImpl>
typealias ImportKey = StubIndexKey<String?, ImportDeclImpl>

/**
 * The Finder uses indexes and stubs to traverse and find psi elements quickly
 */
class Find(val project: Project) {

    fun topLevelValuesInModule(moduleName: String) = values(topLevelValuesInModuleKey, moduleName)
    fun exportedTopLevelValuesInModule(moduleName: String) = values(exportedTopLevelValuesInModuleKey, moduleName)
    fun importedValuesInModule(moduleName: String): Sequence<ValueGroupDeclarationImpl> =
        imports(importWithoutAliasInModuleKey, moduleName)
            .asSequence()
            .flatMap(this::valuesFromImport)

    fun valuesFromImport(import: ImportDeclImpl): Sequence<ValueGroupDeclarationImpl> = sequence {
        val exported = exportedTopLevelValuesInModule(import.importedModule)
        val importItems = import.importItems as? ImportItemsMixin
        yieldAll(when {
            importItems == null -> exported
            importItems.isHiding -> exported.filter { it.name !in importItems.values }
            else -> exported.filter { it.name in importItems.values }
        })
        for (recursiveImport in exportedImportsInModule(import.importedModule)) {
            yieldAll(valuesFromImport(recursiveImport))
        }
    }

    fun exportedImportsInModule(moduleName: String) = imports(exportedImportsInModuleKey, moduleName)

    fun values(key: ValueGroupKey, value: String, scope: GlobalSearchScope? = null): Collection<ValueGroupDeclarationImpl> =
        StubIndex.getElements(key, value, project, scope, ValueGroupDeclarationImpl::class.java)

    fun imports(key: ImportKey, value: String, scope: GlobalSearchScope? = null): Collection<ImportDeclImpl> =
        StubIndex.getElements(key, value, project, scope, ImportDeclImpl::class.java)

    abstract class ImportIndex(
        private val version: Int,
        private val key: ImportKey
    ) : StringStubIndexExtension<ImportDeclImpl>() {
        override fun getVersion() = version
        override fun getKey(): ImportKey = key
    }

    class ImportWithoutAliasInModuleIndex : ImportIndex(0, importWithoutAliasInModuleKey)
    class ExportedImportsInModuleIndex : ImportIndex(0, exportedImportsInModuleKey)


    abstract class ValueGroupIndex(
        private val version: Int,
        private val key: ValueGroupKey
    ) : StringStubIndexExtension<ValueGroupDeclarationImpl>() {
        override fun getVersion() = version
        override fun getKey(): ValueGroupKey = key
    }

    class TopLevelValuesInModuleIndex : ValueGroupIndex(0, topLevelValuesInModuleKey)
    class ExportedTopLevelValuesInModuleIndex : ValueGroupIndex(0, exportedTopLevelValuesInModuleKey)

    companion object {
        val importWithoutAliasInModuleKey: ImportKey = createIndexKey("purescript.import_without_alias_in_module")
        val exportedImportsInModuleKey: ImportKey = createIndexKey("purescript.exported_imports_in_module")
        val topLevelValuesInModuleKey: ValueGroupKey =
            createIndexKey("purescript.top_level_values_in_module")
        val exportedTopLevelValuesInModuleKey: ValueGroupKey =
            createIndexKey("purescript.exported_top_level_values_in_module")
    }
}