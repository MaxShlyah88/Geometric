package org.example;

public class Rectangle extends GeometricFigure {
    private double width;
    private double height;

    private Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
        validate();
    }

    // Фабричный метод для создания
    public static Rectangle create(double width, double height) {
        return new Rectangle(width, height);
    }

    @Override
    public void validate() {
        if (width <= 0) {
            throw new IllegalArgumentException("Ширина должна быть больше 0. Получено: " + width);
        }
        if (height <= 0) {
            throw new IllegalArgumentException("Высота должна быть больше 0. Получено: " + height);
        }
        if (Double.isInfinite(width) || Double.isNaN(width) ||
                Double.isInfinite(height) || Double.isNaN(height)) {
            throw new IllegalArgumentException("Некорректные значения сторон прямоугольника");
        }
    }

    @Override
    public double calculateArea() {
        return width * height;
    }

    @Override
    public double calculatePerimeter() {
        return 2 * (width + height);
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new IllegalArgumentException("Коэффициент масштабирования должен быть больше 0");
        }
        width *= factor;
        height *= factor;
    }

    @Override
    public double calculateIncircleRadius() {
        return Math.min(width, height) / 2; // Для прямоугольника
    }

    @Override
    public String getInfo() {
        return String.format("Прямоугольник: ширина = %s, высота = %s, площадь = %s, периметр = %s",
                formatDouble(width), formatDouble(height),
                formatDouble(calculateArea()), formatDouble(calculatePerimeter()));
    }

    public double getWidth() {
        return width;
    }

    public double getHeight() {
        return height;
    }
}