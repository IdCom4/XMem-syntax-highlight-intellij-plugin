package com.idcom4.xmemsyntaxhighlight;
import com.intellij.openapi.fileTypes.LanguageFileType;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

import javax.swing.*;

public class XmemFileType extends LanguageFileType {
    public static final XmemFileType INSTANCE = new XmemFileType();

    private XmemFileType() {
        super(XmemLanguage.INSTANCE);
    }

    @NotNull
    @Override
    public String getName() {
        return "Xmem";
    }

    @NotNull
    @Override
    public String getDescription() {
        return "Xmem assembly source file";
    }

    @NotNull
    @Override
    public String getDefaultExtension() {
        return "xmem";
    }

    @Nullable
    @Override
    public Icon getIcon() {
        return XmemIcons.FILE;
    }
}