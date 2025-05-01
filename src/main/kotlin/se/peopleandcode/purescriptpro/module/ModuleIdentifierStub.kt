package se.peopleandcode.purescriptpro.module

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import se.peopleandcode.purescriptpro.gen.psi.ModuleHead

class ModuleIdentifierStub(val moduleName: String, parent: StubElement<out PsiElement?>?) :
    StubBase<ModuleHead>(parent, ModuleIdentifierElementType)