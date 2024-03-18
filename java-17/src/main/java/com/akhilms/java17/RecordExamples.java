package com.akhilms.java17;

/**
 * Java 17 - Records (JEP 395, finalised from Java 16)
 * Key feature: Immutable data classes with zero boilerplate.
 * Auto-generates: constructor, getters, equals, hashCode, toString.
 */
public class RecordExamples {

    // Basic record — replaces ~50 lines of boilerplate POJO
    record Point(double x, double y) {

        // Compact canonical constructor — validation without repeating assignments
        Point {
            if (Double.isNaN(x) || Double.isNaN(y)) {
                throw new IllegalArgumentException("Coordinates cannot be NaN");
            }
        }

        // Custom instance method
        double distanceTo(Point other) {
            return Math.sqrt(Math.pow(this.x - other.x, 2) + Math.pow(this.y - other.y, 2));
        }

        // Static factory
        static Point origin() {
            return new Point(0, 0);
        }
    }

    // Record as DTO — perfect for API responses
    record UserDto(String id, String name, String email) {}

    // Nested records
    record Address(String street, String city, String country) {}
    record Employee(String name, String role, Address address) {}

    // Record implementing interface
    interface Describable {
        String describe();
    }

    record Product(String name, double price) implements Describable {
        @Override
        public String describe() {
            return String.format("%s costs %.2f EUR", name, price);
        }
    }

    public static void main(String[] args) {
        Point p1 = new Point(3.0, 4.0);
        Point p2 = Point.origin();

        System.out.println("Point: " + p1);                            // auto toString
        System.out.println("x=" + p1.x() + ", y=" + p1.y());          // auto accessors
        System.out.println("Distance to origin: " + p1.distanceTo(p2));
        System.out.println("p1.equals(p1): " + p1.equals(new Point(3.0, 4.0)));  // auto equals

        UserDto user = new UserDto("U001", "Akhil", "akhil@example.com");
        System.out.println("User: " + user);

        Address addr = new Address("MG Road", "Bengaluru", "India");
        Employee emp = new Employee("Akhil", "Software Developer", addr);
        System.out.println("Employee: " + emp);

        Product p = new Product("Laptop", 1299.99);
        System.out.println(p.describe());

        // Records work well in collections and streams
        java.util.List<UserDto> users = java.util.List.of(
                new UserDto("1", "Alice", "alice@test.com"),
                new UserDto("2", "Bob", "bob@test.com")
        );
        users.stream()
                .map(UserDto::name)
                .forEach(System.out::println);
    }
}
