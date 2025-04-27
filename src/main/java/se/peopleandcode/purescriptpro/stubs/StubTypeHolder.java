package se.peopleandcode.purescriptpro.stubs;

public interface StubTypeHolder {
    PurescriptModuleHeadElementType MODULE_HEAD = PurescriptModuleHeadElementType.INSTANCE;
    static PurescriptModuleHeadElementType getType(String name) {
        return MODULE_HEAD;
    }
}
