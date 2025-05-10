package se.peopleandcode.purescriptpro

import com.intellij.openapi.application.WriteAction
import com.intellij.openapi.fileTypes.FileTypeManager
import com.intellij.testFramework.IndexingTestUtil
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import com.intellij.util.ThrowableRunnable
import se.peopleandcode.purescriptpro.file.PurescriptFileType

class FileTypeTest : BasePlatformTestCase() {

    fun testFileGetsTheCorrectFileType() {
        val file = myFixture.configureByText(PurescriptFileType, "module Foo where\n")
        assertTrue(file.fileType is PurescriptFileType)
    }

    fun testFileTypeIsRegistered() {
        val fileTypeManager = FileTypeManager.getInstance()
        WriteAction.runAndWait<RuntimeException?>(ThrowableRunnable {
            fileTypeManager.associateExtension(PurescriptFileType, "purs")
            IndexingTestUtil.waitUntilIndexesAreReadyInAllOpenedProjects()
        })
        val fileTypeByExtension = fileTypeManager.getFileTypeByExtension("purs")
        assertEquals(PurescriptFileType, fileTypeByExtension)
    }
}

