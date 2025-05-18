package se.peopleandcode.purescriptpro.file

import com.intellij.psi.stubs.PsiFileStubImpl
import com.intellij.psi.tree.IStubFileElementType
import se.peopleandcode.purescriptpro.module.ModuleIdentifierMixin

class PurescriptFileStub(file: PurescriptFile) : PsiFileStubImpl<PurescriptFile>(file) {
    override fun getType(): IStubFileElementType<PurescriptFileStub> =
        PurescriptIFileElementType

    val moduleName: String
        get() = childrenStubs
            .filterIsInstance<ModuleIdentifierMixin.Stub>()
            .first()
            .moduleName
}