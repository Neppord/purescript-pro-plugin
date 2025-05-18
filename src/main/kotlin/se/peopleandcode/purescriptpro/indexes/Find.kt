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

    fun importedValueInModule(valueName:String, moduleName: String): ValueGroupDeclarationImpl? =
        Query(this, valueName, moduleName).find()
    
    class Query(val find: Find, val valueName: String, val moduleName: String) {
        val visited = mutableSetOf<String>()
        fun find(): ValueGroupDeclarationImpl? = find(moduleName)
        fun find(at:String): ValueGroupDeclarationImpl? {
            if (at in visited) return null
            visited.add(at)

            val imports = find.imports(importWithoutAliasInModuleKey, moduleName)
            for (import in imports) {
                val res = valueFromImport(import)
                if (res != null) return res
            }
            return null
        }

        private fun valueFromImport(import: ImportDeclImpl): ValueGroupDeclarationImpl? {
            val importItems = import.importItems as? ImportItemsMixin
            return when {
                importItems == null -> importAll(import.importedModule)
                importItems.isHiding -> importAllBut(import.importedModule, importItems.values)
                else -> importOnly(import.importedModule, importItems.values)
            }
        }

        private fun importOnly(importedModule: String, values: Set<String>): ValueGroupDeclarationImpl? {
            if (valueName !in values) return null
            if (importedModule in visited) return null
            // cant add module if we have not imported all values
            return local(importedModule) ?: recursive(importedModule)
        }

        private fun importAllBut(importedModule: String, values: Set<String>): ValueGroupDeclarationImpl? {
            if (valueName in values) return null
            if (importedModule in visited) return null
            // cant add module if we have not imported all values
            return local(importedModule) ?: recursive(importedModule)
        }

        private fun importAll(importedModule: String): ValueGroupDeclarationImpl? {
            if (importedModule in visited) return null
            visited.add(importedModule)
            return local(importedModule) ?: recursive(importedModule)
        }

        private fun recursive(importedModule: String): ValueGroupDeclarationImpl? {
            for (recursiveImport in find.exportedImportsInModule(importedModule)) {
                val export = valueFromImport(recursiveImport)
                if (export != null) return export
            }
            return null
        }


        private fun local(moduleName: String): ValueGroupDeclarationImpl? =
            find.exportedTopLevelValuesInModule(moduleName)
                .firstOrNull { it.name == valueName }
    }

    fun valuesFromImport(import: ImportDeclImpl): Sequence<ValueGroupDeclarationImpl> = sequence {
        val exported = exportedTopLevelValuesInModule(import.importedModule)
        val importItems = import.importItems as? ImportItemsMixin
        if (importItems == null) yieldAll(exported)
        else {
            val set = importItems.values
            if (importItems.isHiding) for (e in exported) if (e.name !in set) yield(e)
            else for (e in exported) if (e.name in set) yield(e)
        }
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