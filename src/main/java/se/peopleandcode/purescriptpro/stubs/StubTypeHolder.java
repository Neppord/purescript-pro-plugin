package se.peopleandcode.purescriptpro.stubs;
import se.peopleandcode.purescriptpro.imports.ImportMixin;
import se.peopleandcode.purescriptpro.module.ModuleIdentifierMixin;
import se.peopleandcode.purescriptpro.module.ModuleReferenceMixin;

public interface StubTypeHolder {
    ModuleIdentifierMixin.Type MODULE_IDENTIFIER = ModuleIdentifierMixin.Type.INSTANCE;
    ModuleReferenceMixin.Type MODULE_REFERENCE = ModuleReferenceMixin.Type.INSTANCE;
    ImportMixin.Type IMPORT = ImportMixin.Type.INSTANCE;
}
