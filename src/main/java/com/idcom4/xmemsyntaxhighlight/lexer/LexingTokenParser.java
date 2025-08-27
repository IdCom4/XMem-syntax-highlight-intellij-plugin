package com.idcom4.xmemsyntaxhighlight.lexer;

import com.intellij.psi.tree.IElementType;

public abstract class LexingTokenParser {

    public record Result(int consumed, IElementType tokenType) {}

    abstract public Result tryParse(String buffer);

}
