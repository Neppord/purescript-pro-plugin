package se.peopleandcode.purescriptpro.value

import com.intellij.lang.ASTNode
import com.intellij.openapi.util.NlsSafe
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiNameIdentifierOwner
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.IndexSink
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import com.intellij.psi.util.PsiTreeUtil
import org.jetbrains.concurrency.first
import se.peopleandcode.purescriptpro.file.PurescriptFileStub
import se.peopleandcode.purescriptpro.file.PurescriptIFileElementType
import se.peopleandcode.purescriptpro.gen.impl.ValueGroupDeclarationImpl
import se.peopleandcode.purescriptpro.gen.psi.Declarations
import se.peopleandcode.purescriptpro.gen.psi.ValueDeclaration
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.gen.psi.ValueSignatureDeclaration
import se.peopleandcode.purescriptpro.indexes.topLevelValueKey
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ValueGroupDeclarationMixin :
    PurescriptStubBasedPsiElement<ValueGroupDeclarationMixin.Stub>,
    ValueGroupDeclaration,
    PsiNameIdentifierOwner
{
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    class Stub(
        parent: StubElement<out PsiElement?>?,
        val name: String,
        val isToplevel: Boolean,
    ) : PurescriptStubElement<ValueGroupDeclaration>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ValueGroupDeclaration>("VALUE_GROUP_DECLARATION") {
        override fun createPsi(stub: Stub): ValueGroupDeclaration =
            ValueGroupDeclarationImpl(stub, this)
        override fun createStub(psi: ValueGroupDeclaration, parentStub: StubElement<out PsiElement?>?): Stub {
            val name = psi.nameIdentifier?.text ?: error("ValueGroupDeclaration has no name")
            val isToplevel = psi.parent is Declarations
            return Stub(parentStub, name, isToplevel)
        }

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.name)
            dataStream.writeBoolean(stub.isToplevel)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                parentStub,
                dataStream.readNameString()!!,
                dataStream.readBoolean(),
            )

        override fun indexStub(stub: Stub, sink: IndexSink) {
            if (stub.isToplevel) sink.occurrence(topLevelValueKey, stub.name)
        }
    }

    override fun setName(name: @NlsSafe String): PsiElement? {
        return null
    }

    override fun getName(): String? {
        return stub?.name ?: nameIdentifier.text
    }

    override fun getNameIdentifier(): PsiElement {
        return valueDeclarationList.firstOrNull()?.identifierList?.firstOrNull()
            ?: valueSignatureDeclarationList.first().valueSignature.identifier
    }

    override fun getTextOffset(): Int {
        return nameIdentifier.textOffset
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
