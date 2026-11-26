package validation;

import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Object> testObjects = List.of(
                new Student("Павлович Богдан", 18, "bohdan@univ.edu.ua"), // Валідний
                new Student("   ", 14, "invalid-email"),                   // 3 порушення
                new Course("Об'єктно-орієнтоване програмування", 5, "CS-204"), // Валідний
                new Course("", 15, "cs204")                                // 3 порушення (параметри за замовчуванням)
        );

        System.out.println("ЗВІТ ПРО ВАЛІДАЦІЮ МОДЕЛЕЙ");
        int totalViolations = 0;

        for (int i = 0; i < testObjects.size(); i++) {
            Object item = testObjects.get(i);
            List<String> errors = Validator.validate(item);
            System.out.printf("\nОб'єкт #%d (%s): ", i + 1, item.getClass().getSimpleName());

            if (errors.isEmpty()) {
                System.out.println("УСПІШНО (порушень не виявлено)");
            } else {
                System.out.println("ВИЯВЛЕНО ПОРУШЕННЯ (" + errors.size() + "):");
                errors.forEach(err -> System.out.println("  - " + err));
                totalViolations += errors.size();
            }
        }

        System.out.println("\n==================================");
        System.out.println("Всього перевірено об'єктів: " + testObjects.size());
        System.out.println("Загальна кількість попереджень/порушень: " + totalViolations);
    }
}
