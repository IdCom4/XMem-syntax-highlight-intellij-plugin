package com.idcom4.xmemsyntaxhighlight.lexer;

import com.idcom4.xmemsyntaxhighlight.XmemTypes;

import java.util.List;

public class CommentTokenParser extends LexingTokenParser {

    public Result tryParse(String buffer) {
         if (buffer.charAt(0) != '#') return new Result(0, null);

         int consumed = 0;
         while (consumed < buffer.length() && buffer.charAt(consumed) != '\n')
             consumed++;

         return new Result(consumed, XmemTypes.COMMENT);
    }

}
