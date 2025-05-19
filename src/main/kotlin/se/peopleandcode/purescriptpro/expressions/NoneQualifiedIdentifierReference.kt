package se.peopleandcode.purescriptpro.expressions

import com.intellij.openapi.util.NlsSafe
import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiReferenceBase
import com.intellij.psi.search.GlobalSearchScope.fileScope
import com.intellij.psi.stubs.StubIndex
import com.intellij.psi.util.parents
import se.peopleandcode.purescriptpro.file.PurescriptFile
import se.peopleandcode.purescriptpro.gen.impl.NamedBinderImpl
import se.peopleandcode.purescriptpro.gen.impl.ValueDeclarationImpl
import se.peopleandcode.purescriptpro.gen.impl.ValueGroupDeclarationImpl
import se.peopleandcode.purescriptpro.gen.psi.QualifiedIdentifierExpression
import se.peopleandcode.purescriptpro.gen.psi.ValueDeclaration
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.indexes.Find
import se.peopleandcode.purescriptpro.indexes.topLevelValueKey

class NoneQualifiedIdentifierReference(element: QualifiedIdentifierExpression) :
    PsiReferenceBase<QualifiedIdentifierExpression>(
        element,
        TextRange.create(0, element.textLength)
    ) {
    val project = element.project
    val name: String = element.identifier.text
    val containingFile get() = element.containingFile as PurescriptFile
    val moduleName get() = containingFile.moduleName

    override fun resolve(): PsiElement? {
        for (p in element.parents(withSelf = false)) {
            when (p) {
                is ValueDeclarationImpl -> p
                    .binderAtomList
                    .mapNotNull { it.namedBinder }
                    .firstOrNull { it.name == name }
                    ?.also { return it }
            }
        }
        val local = StubIndex.getElements(
            topLevelValueKey,
            name,
            project,
            fileScope(element.originalElement.containingFile),
            ValueGroupDeclaration::class.java
        ).firstOrNull()
        return local ?: Find(project).importedValueInModule(name, moduleName)
    }

    override fun getVariants(): Array<out Any?> {
        val find = Find(project)
        val declarations = find.topLevelValuesInModule(moduleName) +
                find.importedValuesInModule(moduleName)
        return declarations.toTypedArray()
    }

    override fun isReferenceTo(defenition: PsiElement): Boolean {
        return when (defenition) {
            is ValueGroupDeclarationImpl -> defenition.name == name
            is NamedBinderImpl -> defenition.name == name
            else -> false
        } && super.isReferenceTo(defenition)
    }

    override fun getCanonicalText(): @NlsSafe String = "$moduleName.$name"
}