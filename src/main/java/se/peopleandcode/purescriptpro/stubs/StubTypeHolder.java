package se.peopleandcode.purescriptpro.stubs;
import se.peopleandcode.purescriptpro.imports.*;
import se.peopleandcode.purescriptpro.module.ModuleIdentifierMixin;
import se.peopleandcode.purescriptpro.module.ModuleReferenceMixin;
import se.peopleandcode.purescriptpro.module.ValueExportMixin;
import se.peopleandcode.purescriptpro.value.ValueGroupDeclarationMixin;

public interface StubTypeHolder {
    ModuleIdentifierMixin.Type MODULE_IDENTIFIER = ModuleIdentifierMixin.Type.INSTANCE;
    ValueExportMixin.Type VALUE_EXPORT_ITEM = ValueExportMixin.Type.INSTANCE;
    ImportMixin.Type IMPORT = ImportMixin.Type.INSTANCE;
    ModuleReferenceMixin.Type MODULE_REFERENCE = ModuleReferenceMixin.Type.INSTANCE;
    ClassImportItemMixin.Type CLASS_IMPORT_ITEM = ClassImportItemMixin.Type.INSTANCE;
    KindImportItemMixin.Type KIND_IMPORT_ITEM = KindImportItemMixin.Type.INSTANCE;
    SymbolImportItemMixin.Type SYMBOL_IMPORT_ITEM = SymbolImportItemMixin.Type.INSTANCE;
    TypeImportItemMixin.Type TYPE_IMPORT_ITEM = TypeImportItemMixin.Type.INSTANCE;
    TypeSymbolImportItemMixin.Type TYPE_SYMBOL_IMPORT_ITEM = TypeSymbolImportItemMixin.Type.INSTANCE;
    ValueGroupDeclarationMixin.Type VALUE_GROUP_DECLARATION = ValueGroupDeclarationMixin.Type.INSTANCE;
}
