package se.peopleandcode.purescriptpro.module

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import se.peopleandcode.purescriptpro.gen.psi.ModuleHead
import se.peopleandcode.purescriptpro.gen.psi.ModuleReference

class ModuleReferenceStub(val moduleName: String, parent: StubElement<out PsiElement?>?) :
    StubBase<ModuleReference>(parent, ModuleReferenceElementType)