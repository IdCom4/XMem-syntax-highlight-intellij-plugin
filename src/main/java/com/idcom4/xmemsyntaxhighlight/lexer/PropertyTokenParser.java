package com.idcom4.xmemsyntaxhighlight.lexer;

import com.idcom4.xmemsyntaxhighlight.XmemTypes;

import java.util.List;

public class PropertyTokenParser extends LexingTokenParser {

    public final static List<String> PROPERTIES = List.of(
            "$",
            "byte_encoding",
            "total_size"
    );

    public Result tryParse(String buffer) {
         String found = PROPERTIES.stream().filter(buffer::startsWith).findFirst().orElse(null);
         if (found == null) return new Result(0, null);

         return new Result(found.length(), XmemTypes.PROPERTY);
    }

}
