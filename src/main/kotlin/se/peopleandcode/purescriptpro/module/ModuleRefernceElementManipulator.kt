package se.peopleandcode.purescriptpro.module

import com.intellij.openapi.util.TextRange
import com.intellij.psi.AbstractElementManipulator
import com.intellij.psi.PsiFileFactory
import com.intellij.psi.util.PsiTreeUtil
import se.peopleandcode.purescriptpro.gen.psi.ModuleReference

class ModuleRefernceElementManipulator: AbstractElementManipulator<ModuleReference>() {
    override fun handleContentChange(
        element: ModuleReference,
        range: TextRange,
        newContent: String?
    ): ModuleReference? {
        val oldText: String = element.text
        val prefix = oldText.substring(0, range.startOffset)
        val postfix = oldText.substring(range.endOffset)
        val newText = "$prefix$newContent$postfix"
        val fileType = element.containingFile.fileType
        val fileFactory = PsiFileFactory.getInstance(element.project)
        val extension = fileType.defaultExtension
        val fileName = "__.$extension"
        val fromText = fileFactory.createFileFromText(fileName, fileType, newText)
        val element = fromText.findElementAt(0)
        val newElement = PsiTreeUtil.getParentOfType(element, ModuleReference::class.java, false)
        checkNotNull(newElement) { "$fileType $extension $newText" }
        return element?.replace(newElement) as ModuleReference?
    }
}