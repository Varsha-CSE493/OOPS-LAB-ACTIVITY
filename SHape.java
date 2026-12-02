package Exp5;

public class Main {

    static class Shape {
        
    }

    static class Circle extends Shape {

        void calculateArea(double radius) {
            double area = 3.14 * radius * radius;
            System.out.println("Area of Circle = " + area);
        }
    }

    static class Rectangle extends Shape {

        void calculateArea(double length, double width) {
            double area = length * width;
            System.out.println("Area of Rectangle = " + area);
        }
    }

    public static void main(String[] args) {

        Circle c = new Circle();
        Rectangle r = new Rectangle();

        c.calculateArea(50);
        r.calculateArea(25, 10);

        System.out.println("----------------------------");
        System.out.println("Name: YOGADHARSHINI S");
        System.out.println("Reg. no: 2117250020524");
        System.out.println("----------------------------");
    }
}