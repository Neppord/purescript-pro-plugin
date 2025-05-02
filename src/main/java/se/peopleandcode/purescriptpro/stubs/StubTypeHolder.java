package se.peopleandcode.purescriptpro.stubs;

import se.peopleandcode.purescriptpro.imports.ImportElementType;
import se.peopleandcode.purescriptpro.module.ModuleIdentifierElementType;
import se.peopleandcode.purescriptpro.module.ModuleReferenceElementType;

public interface StubTypeHolder {
    ModuleIdentifierElementType MODULE_IDENTIFIER = ModuleIdentifierElementType.INSTANCE;
    ModuleReferenceElementType MODULE_REFERENCE = ModuleReferenceElementType.INSTANCE;
    ImportElementType IMPORT = ImportElementType.INSTANCE;
}
