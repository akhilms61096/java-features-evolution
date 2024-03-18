package com.akhilms.java17;

/**
 * Java 17 - Sealed Classes (JEP 409)
 * Key feature: Restrict which classes can extend/implement a type.
 * Makes class hierarchies explicit and exhaustive — works perfectly with pattern matching.
 */
public class SealedClassExamples {

    // Sealed interface — only these 3 types can implement it
    sealed interface Shape permits Circle, Rectangle, Triangle {}

    record Circle(double radius) implements Shape {}
    record Rectangle(double width, double height) implements Shape {}
    record Triangle(double base, double height) implements Shape {}

    public static double area(Shape shape) {
        // Pattern matching switch — compiler knows all cases, no default needed
        return switch (shape) {
            case Circle c       -> Math.PI * c.radius() * c.radius();
            case Rectangle r    -> r.width() * r.height();
            case Triangle t     -> 0.5 * t.base() * t.height();
        };
    }

    // Sealed class hierarchy for API responses
    sealed interface ApiResponse<T> permits ApiResponse.Success, ApiResponse.Failure {}

    record Success<T>(T data, int statusCode) implements ApiResponse<T> {}
    record Failure<T>(String errorMessage, int statusCode) implements ApiResponse<T> {}

    static String handleResponse(ApiResponse<String> response) {
        return switch (response) {
            case Success<String> s  -> "OK [" + s.statusCode() + "]: " + s.data();
            case Failure<String> f  -> "Error [" + f.statusCode() + "]: " + f.errorMessage();
        };
    }

    public static void main(String[] args) {
        System.out.println("Circle area:    " + area(new Circle(5.0)));
        System.out.println("Rectangle area: " + area(new Rectangle(4.0, 6.0)));
        System.out.println("Triangle area:  " + area(new Triangle(3.0, 8.0)));

        System.out.println(handleResponse(new Success<>("User created", 201)));
        System.out.println(handleResponse(new Failure<>("Not found", 404)));
    }
}
