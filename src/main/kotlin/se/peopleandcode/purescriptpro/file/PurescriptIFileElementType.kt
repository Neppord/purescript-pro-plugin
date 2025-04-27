package se.peopleandcode.purescriptpro.file

import com.intellij.psi.PsiFile
import com.intellij.psi.StubBuilder
import com.intellij.psi.stubs.DefaultStubBuilder
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.tree.IStubFileElementType
import se.peopleandcode.purescriptpro.PurescriptLanguage

object PurescriptIFileElementType: IStubFileElementType<PurescriptFileStub>(
    "PurescriptIFileElement",
    PurescriptLanguage
) {
    override fun getStubVersion(): Int = 0
    override fun getBuilder(): StubBuilder? {
        return object : DefaultStubBuilder() {
            override fun createStubForFile(file: PsiFile): StubElement<PurescriptFile> =
                PurescriptFileStub(file as PurescriptFile)
        }
    }
}