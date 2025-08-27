package com.idcom4.xmemsyntaxhighlight;


import com.intellij.lexer.Lexer;
import com.intellij.openapi.editor.DefaultLanguageHighlighterColors;
import com.intellij.openapi.editor.colors.TextAttributesKey;
import com.intellij.openapi.fileTypes.SyntaxHighlighter;
import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;

public class XmemSyntaxHighlighter implements SyntaxHighlighter {
    private static final TextAttributesKey PROPERTY =
            TextAttributesKey.createTextAttributesKey("PROPERTY", DefaultLanguageHighlighterColors.KEYWORD);
    private static final TextAttributesKey SYMBOL =
            TextAttributesKey.createTextAttributesKey("SYMBOL", DefaultLanguageHighlighterColors.IDENTIFIER);
    private static final TextAttributesKey DIRECTIVE =
            TextAttributesKey.createTextAttributesKey("DIRECTIVE", DefaultLanguageHighlighterColors.STATIC_FIELD);
    private static final TextAttributesKey NUMBER_VALUE =
            TextAttributesKey.createTextAttributesKey("NUMBER_VALUE", DefaultLanguageHighlighterColors.INSTANCE_METHOD);
    private static final TextAttributesKey STRING_VALUE =
            TextAttributesKey.createTextAttributesKey("STRING_VALUE", DefaultLanguageHighlighterColors.STRING);
    private static final TextAttributesKey COMMENT =
            TextAttributesKey.createTextAttributesKey("COMMENT", DefaultLanguageHighlighterColors.LINE_COMMENT);
    private static final TextAttributesKey BAD_TOKEN =
            TextAttributesKey.createTextAttributesKey("BAD_TOKEN", DefaultLanguageHighlighterColors.INVALID_STRING_ESCAPE);

    @Override
    public @NotNull Lexer getHighlightingLexer() {
        return new XmemLexer();
    }

    @Override
    public TextAttributesKey @NotNull [] getTokenHighlights(IElementType tokenType) {
        if (tokenType == XmemTypes.PROPERTY) {
            return new TextAttributesKey[]{PROPERTY};
        } else if (tokenType == XmemTypes.SYMBOL) {
            return new TextAttributesKey[]{SYMBOL};
        } else if (tokenType == XmemTypes.DIRECTIVE) {
            return new TextAttributesKey[]{ DIRECTIVE };
        } else if (tokenType == XmemTypes.NUMBER_VALUE) {
            return new TextAttributesKey[]{NUMBER_VALUE};
        } else if (tokenType == XmemTypes.STRING_VALUE) {
            return new TextAttributesKey[]{STRING_VALUE};
        } else if (tokenType == XmemTypes.COMMENT) {
            return new TextAttributesKey[]{ COMMENT };
        } else if (tokenType == TokenType.BAD_CHARACTER) {
            return new TextAttributesKey[]{ BAD_TOKEN };
        } else {
            return TextAttributesKey.EMPTY_ARRAY;
        }
    }
}