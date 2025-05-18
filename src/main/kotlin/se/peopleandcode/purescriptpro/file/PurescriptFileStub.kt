package se.peopleandcode.purescriptpro.file

import com.intellij.psi.stubs.PsiFileStubImpl
import com.intellij.psi.tree.IStubFileElementType
import se.peopleandcode.purescriptpro.module.ExportsMixin
import se.peopleandcode.purescriptpro.module.ModuleIdentifierMixin
import se.peopleandcode.purescriptpro.module.ValueExportMixin

class PurescriptFileStub(file: PurescriptFile) : PsiFileStubImpl<PurescriptFile>(file) {
    override fun getType(): IStubFileElementType<PurescriptFileStub> =
        PurescriptIFileElementType
    val exportsAll: Boolean get() = childrenStubs.none { it is ExportsMixin.Stub }
    val exports: ExportsMixin.Stub? = childrenStubs.firstOrNull { it is ExportsMixin.Stub } as ExportsMixin.Stub?
    val exportItems = exports?.childrenStubs ?: emptyList()
    val valueExports: List<ValueExportMixin.Stub>
        get() = exportItems.filterIsInstance<ValueExportMixin.Stub>()

    val moduleName: String
        get() = childrenStubs
            .filterIsInstance<ModuleIdentifierMixin.Stub>()
            .first()
            .moduleName
}