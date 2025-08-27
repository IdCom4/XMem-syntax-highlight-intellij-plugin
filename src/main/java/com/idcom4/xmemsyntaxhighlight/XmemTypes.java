package com.idcom4.xmemsyntaxhighlight;
import com.intellij.psi.tree.IElementType;

public interface XmemTypes {
    IElementType PROPERTY = new IElementType("PROPERTY", XmemLanguage.INSTANCE);
    IElementType SYMBOL = new IElementType("SYMBOL", XmemLanguage.INSTANCE);
    IElementType DIRECTIVE = new IElementType("DIRECTIVE", XmemLanguage.INSTANCE);
    IElementType NUMBER_VALUE = new IElementType("NUMBER_VALUE", XmemLanguage.INSTANCE);
    IElementType STRING_VALUE = new IElementType("STRING_VALUE", XmemLanguage.INSTANCE);
    IElementType COMMENT = new IElementType("COMMENT", XmemLanguage.INSTANCE);
}