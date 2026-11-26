package validation;

import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.List;

public class Validator {

    public static List<String> validate(Object obj) {
        List<String> violations = new ArrayList<>();
        if (obj == null) {
            violations.add("Об'єкт для валідації є null");
            return violations;
        }

        Class<?> clazz = obj.getClass();
        for (Field field : clazz.getDeclaredFields()) {
            field.setAccessible(true); // Доступ до private полів
            try {
                Object value = field.get(obj);

                // Перевірка @NotBlank
                if (field.isAnnotationPresent(NotBlank.class)) {
                    NotBlank ann = field.getAnnotation(NotBlank.class);
                    if (value == null || value.toString().trim().isEmpty()) {
                        violations.add(formatError(clazz, field, ann.message()));
                    }
                }

                // Перевірка @Range
                if (field.isAnnotationPresent(Range.class) && value instanceof Number num) {
                    Range ann = field.getAnnotation(Range.class);
                    int val = num.intValue();
                    if (val < ann.min() || val > ann.max()) {
                        violations.add(formatError(clazz, field,
                                ann.message() + " [" + ann.min() + ".." + ann.max() + "], передано: " + val));
                    }
                }

                // Перевірка @Pattern
                if (field.isAnnotationPresent(Pattern.class) && value instanceof String str) {
                    Pattern ann = field.getAnnotation(Pattern.class);
                    if (!str.matches(ann.regex())) {
                        violations.add(formatError(clazz, field, ann.message() + " (значення: '" + str + "')"));
                    }
                }
            } catch (IllegalAccessException e) {
                violations.add("Помилка доступу до поля: " + field.getName());
            }
        }
        return violations;
    }

    private static String formatError(Class<?> clazz, Field field, String msg) {
        return String.format("[%s.%s]: %s", clazz.getSimpleName(), field.getName(), msg);
    }
}
