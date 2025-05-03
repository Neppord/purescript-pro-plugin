package se.peopleandcode.purescriptpro.imports

import com.intellij.extapi.psi.StubBasedPsiElementBase
import com.intellij.lang.ASTNode
import com.intellij.psi.PsiElement
import com.intellij.psi.stubs.IStubElementType
import com.intellij.psi.stubs.StubBase
import com.intellij.psi.stubs.StubElement
import com.intellij.psi.stubs.StubInputStream
import com.intellij.psi.stubs.StubOutputStream
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.psi.util.elementType
import se.peopleandcode.purescriptpro.gen.psi.ClassImportItem
import se.peopleandcode.purescriptpro.gen.psi.ProperName
import se.peopleandcode.purescriptpro.stubs.PurescriptStubElementType

abstract class ClassImportItemMixin : StubBasedPsiElementBase<ClassImportItemMixin.Stub>, ClassImportItem {
    constructor(stub: Stub, nodeType: IStubElementType<*, *>) : super(stub, nodeType)
    constructor(node: ASTNode) : super(node)

    override fun toString(): String {
        return "${this::class.simpleName}($elementType)"
    }

    override fun getProperName(): ProperName {
        return notNullChild(PsiTreeUtil.getChildOfType(this, ProperName::class.java))
    }

    class Stub(
        parent: StubElement<out PsiElement?>?,
        val properName: String,
    ) : StubBase<ClassImportItem>(parent, Type)

    object Type :
        PurescriptStubElementType<Stub, ClassImportItem>("CLASS_IMPORT_ITEM") {
        override fun createPsi(stub: Stub): ClassImportItem {
            // This will be implemented by the parser generator
            throw UnsupportedOperationException("This method should be overridden by the parser generator")
        }
        
        override fun createStub(psi: ClassImportItem, parentStub: StubElement<out PsiElement?>?): Stub =
            Stub(
                parentStub,
                psi.properName.text
            )

        override fun serialize(stub: Stub, dataStream: StubOutputStream) {
            dataStream.writeName(stub.properName)
        }

        override fun deserialize(dataStream: StubInputStream, parentStub: StubElement<*>?): Stub =
            Stub(
                parentStub,
                dataStream.readNameString()!!
            )
    }

    companion object {
        @JvmStatic
        fun getType(name: String?): Type = Type
    }
}