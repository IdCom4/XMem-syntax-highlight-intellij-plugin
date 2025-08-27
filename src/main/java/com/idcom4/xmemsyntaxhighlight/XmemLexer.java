package com.idcom4.xmemsyntaxhighlight;

import com.idcom4.xmemsyntaxhighlight.lexer.*;
import com.intellij.lexer.LexerBase;
import com.intellij.psi.TokenType;
import com.intellij.psi.tree.IElementType;
import org.jetbrains.annotations.NotNull;

import java.util.List;

public class XmemLexer extends LexerBase {

    private final List<LexingTokenParser> tokenParsers = List.of(
            new CommentTokenParser(),
            new PropertyTokenParser(),
            new DirectiveTokenParser(),
            new SymbolTokenParser(),
            new NumberValueTokenParser(),
            new StringValueTokenParser()
    );

    private CharSequence buffer;
    private int startOffset;
    private int endOffset;
    private int position;
    private IElementType tokenType;

    @Override
    public void start(@NotNull CharSequence buffer, int startOffset, int endOffset, int initialState) {
        this.buffer = buffer;
        this.startOffset = startOffset;
        this.endOffset = endOffset;
        this.position = startOffset;
        advance();
    }

    @Override
    public void advance() {
        startOffset = position;
        tokenType = null;

        if (position >= endOffset)
            return;

        while (position < endOffset && Character.isWhitespace(buffer.charAt(position)))
            position++;

        if (position != startOffset) {
            tokenType = TokenType.WHITE_SPACE;
            return;
        }

        String subStr = buffer.toString().substring(position);

        for (LexingTokenParser parser : tokenParsers) {
            LexingTokenParser.Result result = parser.tryParse(subStr);
            if (result.tokenType() != null) {
                tokenType = result.tokenType();
                position += result.consumed();

                return ;
            }
        }

        if (tokenType == null)
            tokenType = TokenType.BAD_CHARACTER;

        if (position == startOffset)
            position++;
    }

    @Override
    public int getState() {
        return 0;
    }

    @Override
    public IElementType getTokenType() {
        return tokenType;
    }

    @Override
    public int getTokenStart() {
        return startOffset;
    }

    @Override
    public int getTokenEnd() {
        return position;
    }

    @Override
    public @NotNull CharSequence getBufferSequence() {
        return buffer;
    }

    @Override
    public int getBufferEnd() {
        return endOffset;
    }
}