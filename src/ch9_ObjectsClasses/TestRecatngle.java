package ch9_ObjectsClasses;

public class TestRecatngle {
    public static void main(String[] args){
        Recatangle rec1 = new Recatangle();


        System.out.println("The area of rectangle1 is: " + rec1.getArea(4,3)
        + "\nAnd the perimeter of the area is: " + rec1.getPerimeter(5,6));

        Recatangle rec2 = new Recatangle(8 , 6);


        System.out.println("The area of rectangle1 is: " + rec2.getArea(20,10)
                + "\nAnd the perimeter of the area is: " + rec2.getPerimeter(5,8));
    }
}
