package kms.project;

import org.apache.commons.lang3.StringUtils;

public final class StringUtil {

    public static final String EMPTY_STRING = "";

    private StringUtil() {
    }

    public static String requireNotBlank(String str, String exceptionMessage) {
        if (StringUtils.isBlank(str)) {
            throw new IllegalArgumentException(exceptionMessage);
        } else {
            return str;
        }
    }

    public static boolean isNumeric(String str) {
        return StringUtils.isNumeric(str);
    }

    public static boolean isBlank(String str) {
        return StringUtils.isBlank(str);
    }

    public static boolean isEmpty(String str) {
        return StringUtils.isEmpty(str);
    }
}
