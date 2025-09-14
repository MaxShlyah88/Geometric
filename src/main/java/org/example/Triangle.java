package org.example;

public class Triangle extends GeometricFigure {
    private double sideA;
    private double sideB;
    private double sideC;

    private Triangle(double sideA, double sideB, double sideC) {
        this.sideA = sideA;
        this.sideB = sideB;
        this.sideC = sideC;
        validate();
    }

    // Фабричный метод для создания
    public static Triangle create(double sideA, double sideB, double sideC) {
        return new Triangle(sideA, sideB, sideC);
    }

    @Override
    public void validate() {
        // Проверка положительных сторон
        if (sideA <= 0 || sideB <= 0 || sideC <= 0) {
            throw new IllegalArgumentException("Все стороны треугольника должны быть больше 0. " +
                    "Получено: " + sideA + ", " + sideB + ", " + sideC);
        }

        if (sideA + sideB <= sideC ||
                sideA + sideC <= sideB ||
                sideB + sideC <= sideA) {
            throw new IllegalArgumentException("Не выполняется неравенство треугольника для сторон: " +
                    sideA + ", " + sideB + ", " + sideC);
        }

        if (Double.isInfinite(sideA) || Double.isNaN(sideA) ||
                Double.isInfinite(sideB) || Double.isNaN(sideB) ||
                Double.isInfinite(sideC) || Double.isNaN(sideC)) {
            throw new IllegalArgumentException("Некорректные значения сторон треугольника");
        }
    }

    @Override
    public double calculateArea() {
        // Формула Герона
        double s = calculatePerimeter() / 2;
        return Math.sqrt(s * (s - sideA) * (s - sideB) * (s - sideC));
    }

    @Override
    public double calculatePerimeter() {
        return sideA + sideB + sideC;
    }

    @Override
    public void resize(double factor) {
        if (factor <= 0) {
            throw new IllegalArgumentException("Коэффициент масштабирования должен быть больше 0");
        }
        sideA *= factor;
        sideB *= factor;
        sideC *= factor;
    }

    @Override
    public double calculateIncircleRadius() {
        // r = 2S / P
        double area = calculateArea();
        double perimeter = calculatePerimeter();
        return (2 * area) / perimeter;
    }

    @Override
    public String getInfo() {
        return String.format("Треугольник: стороны = %s, %s, %s, площадь = %s, периметр = %s",
                formatDouble(sideA), formatDouble(sideB), formatDouble(sideC),
                formatDouble(calculateArea()), formatDouble(calculatePerimeter()));
    }

    public double getSideA() {
        return sideA;
    }

    public double getSideB() {
        return sideB;
    }

    public double getSideC() {
        return sideC;
    }
}