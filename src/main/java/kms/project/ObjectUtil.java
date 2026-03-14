package kms.project;

import org.apache.commons.lang3.ObjectUtils;

import java.util.Objects;

public final class ObjectUtil {

    private ObjectUtil() {
    }

    public static boolean isNull(Object obj) {
        return Objects.isNull(obj);
    }

    public static boolean isEmpty(Object obj) {
        return ObjectUtils.isEmpty(obj);
    }
}
