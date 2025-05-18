package se.peopleandcode.purescriptpro.expressions

import com.intellij.openapi.util.TextRange
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiReferenceBase
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.psi.stubs.StubIndex
import se.peopleandcode.purescriptpro.file.PurescriptFile
import se.peopleandcode.purescriptpro.file.PurescriptFileStub
import se.peopleandcode.purescriptpro.gen.psi.QualifiedIdentifierExpression
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.indexes.Find
import se.peopleandcode.purescriptpro.indexes.topLevelValueKey

class NoneQualifiedIdentifierReference(element: QualifiedIdentifierExpression) :
    PsiReferenceBase<QualifiedIdentifierExpression>(
        element,
        TextRange.create(0, element.textLength)
    ) {
    val scope = GlobalSearchScope.fileScope(element.originalElement.containingFile)
    val project = element.project
    val name = element.identifier.text

    override fun resolve(): PsiElement? = StubIndex.getElements(
        topLevelValueKey,
        name,
        project,
        scope,
        ValueGroupDeclaration::class.java
    ).firstOrNull()

    override fun getVariants(): Array<out Any?> {
        val file = element.containingFile as PurescriptFile
        val moduleName = file.moduleName
        val find = Find(project)
        val declarations = find.topLevelValuesInModule(moduleName) +
                find.importedValuesInModule(moduleName)
        return declarations.toTypedArray()
    }
}