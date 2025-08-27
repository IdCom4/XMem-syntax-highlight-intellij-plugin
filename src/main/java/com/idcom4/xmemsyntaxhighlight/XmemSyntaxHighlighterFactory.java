package com.idcom4.xmemsyntaxhighlight;
import com.intellij.openapi.fileTypes.SingleLazyInstanceSyntaxHighlighterFactory;
import com.intellij.openapi.fileTypes.SyntaxHighlighter;
import org.jetbrains.annotations.NotNull;

public class XmemSyntaxHighlighterFactory extends SingleLazyInstanceSyntaxHighlighterFactory {

    @Override
    protected @NotNull SyntaxHighlighter createHighlighter() {
        return new XmemSyntaxHighlighter();
    }
}
