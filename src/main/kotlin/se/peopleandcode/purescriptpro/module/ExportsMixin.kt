package se.peopleandcode.purescriptpro.module

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.*
import se.peopleandcode.purescriptpro.gen.impl.ExportsImpl
import se.peopleandcode.purescriptpro.gen.psi.Exports
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ExportsMixin :
    PurescriptStubBasedPsiElement<ExportsMixin.Stub>,
    Exports
{
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    class Stub(parent: StubElement<out PsiElement?>?) :
        PurescriptStubElement<Exports>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, Exports>("EXPORTS") {

        override fun createPsi(stub: Stub) = ExportsImpl(stub, this)

        override fun createStub(psi: Exports, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(parentStub)

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(parentStub)

    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
