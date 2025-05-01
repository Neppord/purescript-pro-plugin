package se.peopleandcode.purescriptpro.parser

import com.intellij.lang.ASTNode
import com.intellij.lang.ParserDefinition
import com.intellij.lang.PsiParser
import com.intellij.lexer.Lexer
import com.intellij.openapi.project.Project
import com.intellij.psi.FileViewProvider
import com.intellij.psi.PsiElement
import com.intellij.psi.PsiFile
import com.intellij.psi.tree.IFileElementType
import com.intellij.psi.tree.TokenSet
import se.peopleandcode.purescriptpro.parser.PurescriptLexer
import se.peopleandcode.purescriptpro.file.PurescriptFile
import se.peopleandcode.purescriptpro.file.PurescriptIFileElementType
import se.peopleandcode.purescriptpro.gen.PurescriptParser
import se.peopleandcode.purescriptpro.gen.PurescriptTokens

class PurescriptParserDefinition: ParserDefinition {
    override fun createLexer(project: Project?): Lexer = PurescriptLexer()
    override fun createParser(project: Project?): PsiParser = PurescriptParser()
    override fun getFileNodeType(): IFileElementType = PurescriptIFileElementType
    override fun getCommentTokens(): TokenSet = TokenSet.create(
        PurescriptTokens.LINE_COMMENT,
        PurescriptTokens.MULTI_LINE_COMMENT
    )
    override fun getStringLiteralElements(): TokenSet = TokenSet.create(
        PurescriptTokens.RAW_STRING,
        PurescriptTokens.STRING,
    )
    override fun createElement(node: ASTNode?): PsiElement = PurescriptTokens.Factory.createElement(node)
    override fun createFile(viewProvider: FileViewProvider): PsiFile = PurescriptFile(viewProvider)
}