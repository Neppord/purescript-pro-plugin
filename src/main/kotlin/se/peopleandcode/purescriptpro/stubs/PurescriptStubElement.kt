package se.peopleandcode.purescriptpro.stubs

import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import se.peopleandcode.purescriptpro.file.PurescriptFileStub

open class PurescriptStubElement<T : PsiElement>(parent: StubElement<*>?, elementType: IStubElementType<*, *>) :
    StubBase<T>(parent, elementType) {


    val fileStub: PurescriptFileStub
        get() = containingFileStub as PurescriptFileStub

    fun currentModuleName(): String = fileStub.moduleName

}