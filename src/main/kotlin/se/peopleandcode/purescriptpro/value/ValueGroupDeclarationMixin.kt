package se.peopleandcode.purescriptpro.value

import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import com.intellij.psi.util.PsiTreeUtil
import se.peopleandcode.purescriptpro.gen.impl.ValueGroupDeclarationImpl
import se.peopleandcode.purescriptpro.gen.psi.ValueDeclaration
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.gen.psi.ValueSignatureDeclaration
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ValueGroupDeclarationMixin : PurescriptStubBasedPsiElement<ValueGroupDeclarationMixin.Stub>, ValueGroupDeclaration {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    class Stub(
        parent: StubElement<out PsiElement?>?,
        val name: String? = null
    ) : StubBase<ValueGroupDeclaration>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ValueGroupDeclaration>("VALUE_GROUP_DECLARATION") {
        override fun createPsi(stub: Stub): ValueGroupDeclaration =
            ValueGroupDeclarationImpl(stub, this)
        override fun createStub(psi: ValueGroupDeclaration, parentStub: StubElement<out PsiElement?>?): Stub {
            return Stub(
                parentStub,
                psi
                    .valueDeclarationList
                    .first()
                    .identifierList
                    .first()
                    .text,
            )
        }

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.name)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                parentStub,
                dataStream.readNameString(),
            )
    }
    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
