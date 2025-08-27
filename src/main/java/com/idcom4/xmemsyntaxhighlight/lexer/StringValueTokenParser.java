package com.idcom4.xmemsyntaxhighlight.lexer;

import com.idcom4.xmemsyntaxhighlight.XmemTypes;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringValueTokenParser extends LexingTokenParser {

    public Result tryParse(String buffer) {
         Matcher matcher = Pattern.compile("^\"((?:[^\"\\\\]|\\\\[\"\\\\/bfnrt])*)\"").matcher(buffer);
         if (!matcher.find()) return new Result(0, null);

         return new Result(matcher.group(0).length(), XmemTypes.NUMBER_VALUE);
    }

}
