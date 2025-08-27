package com.idcom4.xmemsyntaxhighlight.lexer;

import com.idcom4.xmemsyntaxhighlight.XmemTypes;

import java.util.List;

public class DirectiveTokenParser extends LexingTokenParser {

    public final static List<String> DIRECTIVES = List.of(
            "@",
            "inject",
            "at",
            "relative"
    );

    public Result tryParse(String buffer) {
         String found = DIRECTIVES.stream().filter(buffer::startsWith).findFirst().orElse(null);
         if (found == null) return new Result(0, null);

         return new Result(found.length(), XmemTypes.DIRECTIVE);
    }

}
