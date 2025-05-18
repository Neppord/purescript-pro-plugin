package se.peopleandcode.purescriptpro.stubs

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import se.peopleandcode.purescriptpro.module.ModuleIdentifierMixin

open class PurescriptStubElement<T : PsiElement>(parent: StubElement<*>?, elementType: IStubElementType<*, *>) :
    StubBase<T>(parent, elementType) {
    fun currentModuleName(): String =
        containingFileStub!!
            .childrenStubs
            .filterIsInstance<ModuleIdentifierMixin.Stub>()
            .first()
            .moduleName

}