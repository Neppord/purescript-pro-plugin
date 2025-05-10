package se.peopleandcode.purescriptpro

import com.intellij.openapi.fileTypes.FileTypeManager
import com.intellij.testFramework.TestDataPath
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import se.peopleandcode.purescriptpro.file.PurescriptFileType

@TestDataPath("\$CONTENT_ROOT/testData/reference")
class ReferenceTest: BasePlatformTestCase() {
    fun testReference() {
        myFixture.getReferenceAtCaretPositionWithAssertion("Foo.purs", "Bar.purs")
    }

    override fun getTestDataPath() = "src/test/testData/reference/"
}
