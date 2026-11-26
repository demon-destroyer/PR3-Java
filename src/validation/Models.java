package validation;

class Student {
    @NotBlank(message = "ПІБ студента є обов'язковим")
    private String fullName;

    @Range(min = 16, max = 60, message = "Вік має бути від 16 до 60 років")
    private int age;

    @Pattern(regex = "^[A-Za-z0-9+_.-]+@(.+)$", message = "Невалідний формат email")
    private String email;

    public Student(String fullName, int age, String email) {
        this.fullName = fullName;
        this.age = age;
        this.email = email;
    }
}
class Course {
    @NotBlank
    private String title;

    @Range(min = 1, max = 10)
    private int credits;

    @Pattern(regex = "^[A-Z]{2}-\\d{3}$", message = "Код курсу має відповідати формату XX-000")
    private String code;

    public Course(String title, int credits, String code) {
        this.title = title;
        this.credits = credits;
        this.code = code;
    }
}
