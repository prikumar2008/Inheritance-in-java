package Inheritance.java;

class Circle{
    private double radius;
    public Circle() {
        radius = 2;
    }
    public double area(){
        return  Math.PI * radius * radius;
    }
    public double perimeter(){
        return Math.PI * radius * radius;
    }
}

public class Cylinder extends Circle {
    private double height;
    public Cylinder() {
        height = 10;
    }
    public double volume(){
        return area()*height;
    }
}
class Test{
    public static void main(String[] args) {
        Circle c1 = new Circle();
        Cylinder c2 = new Cylinder();
        System.out.println(c1.area());
        System.out.println(c1.perimeter());
        System.out.println(c2.volume());
    }
}
