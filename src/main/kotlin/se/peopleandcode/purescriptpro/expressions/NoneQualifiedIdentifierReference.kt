package se.peopleandcode.purescriptpro.expressions

import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiReferenceBase
import com.intellij.psi.search.GlobalSearchScope.fileScope
import com.intellij.psi.stubs.StubIndex
import se.peopleandcode.purescriptpro.file.PurescriptFile
import se.peopleandcode.purescriptpro.gen.psi.QualifiedIdentifierExpression
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.indexes.Find
import se.peopleandcode.purescriptpro.indexes.topLevelValueKey

class NoneQualifiedIdentifierReference(element: QualifiedIdentifierExpression) :
    PsiReferenceBase<QualifiedIdentifierExpression>(
        element,
        TextRange.create(0, element.textLength)
    ) {
    val project = element.project
    val name = element.identifier.text

    override fun resolve(): PsiElement? {
        val local = StubIndex.getElements(
            topLevelValueKey,
            name,
            project,
            fileScope(element.originalElement.containingFile),
            ValueGroupDeclaration::class.java
        ).firstOrNull()
        val file = element.containingFile as PurescriptFile
        return local ?: Find(project)
            .importedValuesInModule(file.moduleName)
            .firstOrNull() { it.name == name }
    }

    override fun getVariants(): Array<out Any?> {
        val file = element.containingFile as PurescriptFile
        val moduleName = file.moduleName
        val find = Find(project)
        val declarations = find.topLevelValuesInModule(moduleName) +
                find.importedValuesInModule(moduleName)
        return declarations.toTypedArray()
    }
}