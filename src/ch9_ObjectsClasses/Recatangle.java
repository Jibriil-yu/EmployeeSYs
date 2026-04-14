package ch9_ObjectsClasses;

public class Recatangle {
    double width = 1.0;
    double  height = 2.0;
    double area;
    double Perimeter;

    public Recatangle() {}

    public Recatangle(double newWidth , double Newheight )
    {
        this.height = Newheight;
        this.width = newWidth;
    }
    public double getArea(double width , double height){
        double area = width * height;
        return area;
    }
    public double getPerimeter(double width , double height){
        double Perimeter = 2 * width + 2 * height;
        return Perimeter;
    }

}
