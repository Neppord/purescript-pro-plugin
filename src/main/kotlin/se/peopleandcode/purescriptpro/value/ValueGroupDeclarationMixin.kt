package se.peopleandcode.purescriptpro.value

import com.intellij.lang.ASTNode
import com.intellij.openapi.util.NlsSafe
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiNameIdentifierOwner
import com.intellij.psi.stubs.*
import se.peopleandcode.purescriptpro.file.PurescriptFile
import se.peopleandcode.purescriptpro.file.PurescriptFileStub
import se.peopleandcode.purescriptpro.gen.impl.ValueGroupDeclarationImpl
import se.peopleandcode.purescriptpro.gen.psi.Declarations
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration
import se.peopleandcode.purescriptpro.indexes.Find
import se.peopleandcode.purescriptpro.indexes.topLevelValueKey
import se.peopleandcode.purescriptpro.psi.PurescriptStubBasedPsiElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElement
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ValueGroupDeclarationMixin :
    PurescriptStubBasedPsiElement<ValueGroupDeclarationMixin.Stub>,
    ValueGroupDeclaration,
    PsiNameIdentifierOwner {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    class Stub(
        parent: StubElement<out PsiElement?>?,
        val name: String,
        val isToplevel: Boolean,
        val isExported: Boolean,
    ) : PurescriptStubElement<ValueGroupDeclaration>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ValueGroupDeclarationImpl>("VALUE_GROUP_DECLARATION") {
        override fun createPsi(stub: Stub): ValueGroupDeclarationImpl =
            ValueGroupDeclarationImpl(stub, this)

        override fun createStub(psi: ValueGroupDeclarationImpl, parent: StubElement<out PsiElement?>?): Stub {
            val name = psi.nameIdentifier.text ?: error("ValueGroupDeclaration has no name")
            val isToplevel = psi.parent is Declarations
            val fileStub = when(parent) {
                is PurescriptFileStub -> parent
                is PurescriptStubElement -> parent.fileStub
                else -> error("ValueGroupDeclaration has no parent")
            }
            val isExported = isToplevel &&
                    (fileStub.exportsAll || fileStub.valueExports.any { it.name == name })
            return Stub(parent, name, isToplevel, isExported)
        }

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.name)
            dataStream.writeBoolean(stub.isToplevel)
            dataStream.writeBoolean(stub.isExported)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                parentStub,
                dataStream.readNameString()!!,
                dataStream.readBoolean(),
                dataStream.readBoolean(),
            )

        override fun indexStub(stub: Stub, sink: IndexSink) {
            if (stub.isToplevel) {
                sink.occurrence(topLevelValueKey, stub.name)
                sink.occurrence(Find.topLevelValuesInModuleKey, stub.currentModuleName())
            }
            if(stub.isExported) {
                sink.occurrence(Find.exportedTopLevelValuesInModuleKey, stub.currentModuleName())
            }
        }
    }

    override fun setName(name: @NlsSafe String): PsiElement? = null
    override fun getName(): String? = stub?.name ?: nameIdentifier.text
    override fun getNameIdentifier(): PsiElement {
        return valueDeclarationList.firstOrNull()?.identifierList?.firstOrNull()
            ?: valueSignatureDeclarationList.first().valueSignature.identifier
    }

    val moduleName get() = (containingFile as PurescriptFile).moduleName

    override fun getTextOffset(): Int = nameIdentifier.textOffset

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}
