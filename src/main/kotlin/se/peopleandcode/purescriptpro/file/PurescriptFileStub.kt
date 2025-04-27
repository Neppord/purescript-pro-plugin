package se.peopleandcode.purescriptpro.file

import com.intellij.psi.stubs.PsiFileStubImpl
import com.intellij.psi.tree.IStubFileElementType

class PurescriptFileStub(file: PurescriptFile) : PsiFileStubImpl<PurescriptFile>(file) {
    override fun getType(): IStubFileElementType<PurescriptFileStub> {
        return PurescriptIFileElementType
    }
}