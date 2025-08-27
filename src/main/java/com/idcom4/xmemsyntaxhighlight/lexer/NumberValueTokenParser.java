package com.idcom4.xmemsyntaxhighlight.lexer;

import com.idcom4.xmemsyntaxhighlight.XmemTypes;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class NumberValueTokenParser extends LexingTokenParser {

    public Result tryParse(String buffer) {
         Matcher matcher = Pattern.compile("^([0-9a-fA-F]+)").matcher(buffer);
         if (!matcher.find()) return new Result(0, null);

         return new Result(matcher.group(0).length(), XmemTypes.NUMBER_VALUE);
    }

}
