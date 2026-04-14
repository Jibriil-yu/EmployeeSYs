package ch9_ObjectsClasses;

public class Circle {
    double radius = 2;

    // no argument constructor
    public Circle() {}

    Circle (double radius) {
        this.radius = radius;}

    double getArea(){
        return radius*radius*Math.PI;
    }

    void setRadius (double newRadius){
        radius = newRadius;
    }
    public static void main(String[] args){
        Circle c1 = new Circle();

        System.out.println("The area of circle radius is " +
                c1.radius + "  and the area is" + c1.getArea());

        c1.setRadius(50);

        System.out.println("The area of circle radius is  " +

                 c1.radius + "and the area is" + c1.getArea());

    }

}
