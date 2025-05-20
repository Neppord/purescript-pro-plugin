package se.peopleandcode.purescriptpro

import com.intellij.psi.PsiReference
import com.intellij.testFramework.TestDataPath
import com.intellij.testFramework.assertInstanceOf
import com.intellij.testFramework.fixtures.BasePlatformTestCase
import se.peopleandcode.purescriptpro.gen.psi.ModuleIdentifier
import se.peopleandcode.purescriptpro.gen.psi.NamedBinder
import se.peopleandcode.purescriptpro.gen.psi.ValueGroupDeclaration

@TestDataPath("\$CONTENT_ROOT/testData/reference")
class ReferenceTest: BasePlatformTestCase() {
    override fun getTestDataPath() = "src/test/testData/reference/"
    fun configureByText(vararg fileContents: String): PsiReference {
        val (first, second) = fileContents
            .flatMap { it.split("^---+$".toRegex(RegexOption.MULTILINE)) }
            .map { it.replace("{-caret-}", "<caret>") }
            .partition { "<caret>" !in it }
        for (fileContent in first + second) {
            val moduleNameRegex = "module\\s+([\\w.]+)".toRegex()
            val moduleName = moduleNameRegex.find(fileContent)?.groupValues?.get(1)
                ?: error("Cant find module name")
            myFixture.configureByText("$moduleName.purs", fileContent)
        }
        return myFixture.getReferenceAtCaretPosition()!!;
    }

    fun `test import module name reference resolve to module name`() {
        val reference = configureByText(
            """
                |module Bar where
                |----------------
                |module Foo where
                |import {-caret-}Bar
            """.trimMargin()
        )
        val resolved = reference.resolve()
        assertInstanceOf<ModuleIdentifier>(resolved)
    }

    fun `test expression identifier reference resolve value declaration in same file`() {
        val reference = configureByText(
            """
                |module Foo where
                |x = 1
                |y = {-caret-}x
            """.trimMargin()
        )
        val resolved = reference.resolve()
        assertInstanceOf<ValueGroupDeclaration>(resolved)
        assertEquals("x", (resolved as ValueGroupDeclaration).name)
    }

    fun `test expression identifier reference resolve value declaration in imported file`() {
        val reference = configureByText(
            """
                |module Foo where
                |import Bar
                |y = {-caret-}x
                |---------------
                |module Bar where
                |x = 1
            """.trimMargin()
        )
        val resolved = reference.resolve()
        assertInstanceOf<ValueGroupDeclaration>(resolved)
        assertEquals("x", (resolved as ValueGroupDeclaration).name)
    }

    fun `test expression identifier reference resolve value declaration in imported file using alias`() {
        val reference = configureByText(
            """
                |module Foo where
                |import Bar as B
                |y = {-caret-}B.x
                |---------------
                |module Bar where
                |x = 1
            """.trimMargin()
        )
        val resolved = reference.resolve()
        assertInstanceOf<ValueGroupDeclaration>(resolved)
        assertEquals("x", (resolved as ValueGroupDeclaration).name)
    }

    fun `test expression identifier reference resolve named binder in parameter list`() {
        val reference = configureByText(
            """
                |module Foo where
                |a = 1
                |x a = {-caret-}a
            """.trimMargin()
        )
        val resolved = reference.resolve()
        assertInstanceOf<NamedBinder>(resolved)
        assertEquals("a", (resolved as NamedBinder).name)
    }
}
