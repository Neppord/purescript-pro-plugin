package se.peopleandcode.purescriptpro.stubs

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import se.peopleandcode.purescriptpro.gen.psi.PurescriptModuleHead

class ModuleIdentifierStub(val moduleName: String, parent: StubElement<out PsiElement?>?) :
    StubBase<PurescriptModuleHead>(parent, ModuleHeadElementType)