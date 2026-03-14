package kms.project;

public final class EnumUtil {

    private EnumUtil() {
    }

    public static <E extends Enum<E>> E safeValueOf(Class<E> enumClass, String value) {
        if (value == null) {
            return null;
        }
        try {
            return Enum.valueOf(enumClass, value.toUpperCase());
        } catch (IllegalArgumentException e) {
            return null;
        }
    }
}
