package com.lao.core.constant;

import lombok.experimental.UtilityClass;

@UtilityClass
public class Constant {

  @UtilityClass
  public static final class Sql {

    public static final String RECORD_ACTIVE = "status = 'ACTIVE'";
    public static final String RECORD_NOT_DELETED = "deleted IS NULL OR deleted IS FALSE";
  }

  @UtilityClass
  public static final class SpecialCharacter {

    public static final String QUESTION_MARK = "?";
    public static final String AMPERSAND_SIGN = "&";
    public static final String EQUAL_SIGN = "=";
    public static final String UNDERSCORE_SYMBOL = "_";
    public static final String PERIOD_MARK = ".";
    public static final String SLASH = "/";
    public static final String SLASH_SPACE = "/ ";
    public static final String WHITE_SPACE_CHARACTER = " ";
    public static final String ASTERISK_MARK = "*";
    public static final String HASH_CHARACTER = "#";
    public static final String PERCENTAGE = "%";
    public static final String DOLLAR_SYMBOL = "$";
    public static final String HYPHEN = "-";
    public static final String LEFT_BRACE = "{";
    public static final String RIGHT_BRACE = "}";
    public static final String LEFT_BRACKET = "(";
    public static final String RIGHT_BRACKET = ")";
    public static final String LEFT_SQUARE_BRACKET = "[";
    public static final String RIGHT_SQUARE_BRACKET = "]";
    public static final String VERTICAL_BAR = "\\|";
    public static final String TILDE_SYMBOL = "~";
    public static final String PLUS = "+";
    public static final String SEMICOLON = ";";
    public static final String DOT_CHARACTER = ".";
    public static final String COLON = ":";
    public static final String COMMA = ",";
    public static final String BLANK = "";
    public static final String SPACE = " ";
    public static final String UTC = "UTC";
  }
}
