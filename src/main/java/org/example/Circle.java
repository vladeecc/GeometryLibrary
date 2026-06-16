package org.example;

public class Circle implements Shape {

    private double radius;
    private double diameter;

    public Circle(double radius) {
        this.radius = radius;
        this.diameter = diameter;
    }


    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }


}
