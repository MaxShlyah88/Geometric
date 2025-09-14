package org.example;

public abstract class GeometricFigure {
    public abstract double calculateArea();

    public abstract double calculatePerimeter();

    public abstract void validate();

    public abstract void resize(double factor);

    public abstract String getInfo();

    public abstract double calculateIncircleRadius();

    protected String formatDouble(double value) {
        return String.format("%.2f", value);
    }

}