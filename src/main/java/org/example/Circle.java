package org.example;

public class Circle extends GeometricFigure {
    private double radius;

    private Circle(double radius) {
        this.radius = radius;
        validate();
    }

    // Фабричный метод для создания
    public static Circle create(double radius) {
        return new Circle(radius);
    }

    @Override
    public void validate() {
        if (radius <= 0) {
            throw new IllegalArgumentException("Радиус должен быть больше 0. Получено: " + radius);
        }
        if (Double.isInfinite(radius) || Double.isNaN(radius)) {
            throw new IllegalArgumentException("Некорректное значение радиуса: " + radius);
        }
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * Math.PI * radius;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new IllegalArgumentException("Коэффициент масштабирования должен быть больше 0");
        }
        radius *= factor;
    }

    @Override
    public double calculateIncircleRadius() {
        return radius;
    }

    @Override
    public String getInfo() {
        return String.format("Круг: радиус = %s, площадь = %s, периметр = %s",
                formatDouble(radius), formatDouble(calculateArea()), formatDouble(calculatePerimeter()));
    }

    public double getRadius() {
        return radius;
    }
}