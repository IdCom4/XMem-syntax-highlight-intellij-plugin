package com.idcom4.xmemsyntaxhighlight;

import com.intellij.lang.Language;

public class XmemLanguage extends Language {
    public static final XmemLanguage INSTANCE = new XmemLanguage();

    private XmemLanguage() {
        super("Xmem");
    }
}