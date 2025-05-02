package se.peopleandcode.purescriptpro.imports

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import se.peopleandcode.purescriptpro.gen.psi.ImportDecl
import se.peopleandcode.purescriptpro.gen.psi.ModuleHead
import se.peopleandcode.purescriptpro.module.ModuleReferenceElementType

class ImportStub(
    parent: StubElement<out PsiElement?>?,
    val moduleName: String,
    val isHiding: Boolean,
    val alias: String?,
) :
    StubBase<ImportDecl>(parent, ImportElementType)