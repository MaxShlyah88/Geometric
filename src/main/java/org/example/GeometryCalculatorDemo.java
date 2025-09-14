package org.example;

public class GeometryCalculatorDemo {
    public static void main(String[] args) {
        System.out.println("=== Геометрический калькулятор ===\n");

        try {

            Circle circle = Circle.create(5.0);
            Rectangle rectangle = Rectangle.create(4.0, 6.0);
            Triangle triangle = Triangle.create(3.0, 4.0, 5.0);


            System.out.println(circle.getInfo());
            System.out.println("Радиус вписанной окружности: " + circle.formatDouble(circle.calculateIncircleRadius()));
            System.out.println();

            System.out.println(rectangle.getInfo());
            System.out.println("Радиус вписанной окружности: " + rectangle.formatDouble(rectangle.calculateIncircleRadius()));
            System.out.println();

            System.out.println(triangle.getInfo());
            System.out.println("Радиус вписанной окружности: " + triangle.formatDouble(triangle.calculateIncircleRadius()));
            System.out.println();


            System.out.println("=== Масштабирование фигур ===");
            circle.resize(2.0);
            rectangle.resize(0.5);
            triangle.resize(1.5);

            System.out.println("После масштабирования:");
            System.out.println(circle.getInfo());
            System.out.println(rectangle.getInfo());
            System.out.println(triangle.getInfo());
            System.out.println();


            System.out.println("=== Тестирование валидации ===");
            try {
                Circle.create(-1.0);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка валидации круга: " + e.getMessage());
            }

            try {
                Rectangle.create(0.0, 5.0);
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка валидации прямоугольника: " + e.getMessage());
            }

            try {
                Triangle.create(1.0, 1.0, 3.0); // Нарушает неравенство треугольника
            } catch (IllegalArgumentException e) {
                System.out.println("Ошибка валидации треугольника: " + e.getMessage());
            }

        } catch (Exception e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

}