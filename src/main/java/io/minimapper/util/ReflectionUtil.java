package io.minimapper.util;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Internal reflection helpers **/
public final class ReflectionUtil {


    /**
     * This method obtain, all declared fields inside one class
     * including inheritance class
     * **/
    public static List<Field> getAllFields(Class<?> clazz) {
        List<Field> fields = new ArrayList<>();
        Class<?> current = clazz;

        while(current != null && current != Object.class) {
            fields.addAll(Arrays.asList(current.getDeclaredFields()));
            current  = current.getSuperclass();
        }

        return fields;
    }

    /** Get declared filed by name given **/

    public static Field findField (Class<?> clazz , String name) {
        Class<?> current = clazz;
        Field fieldFound = null;

        while(current != null && current != Object.class) {
            try {
                fieldFound = current.getDeclaredField(name);
            } catch (NoSuchFieldException e) {
                current = current.getSuperclass();
            }
        }

        return fieldFound;
    }


    }

