package ch9_ObjectsClasses;

public class Student {
    int ID ;
    String name;
    String add;

    public Student(){
        // no argument constructor
    };

    public Student(int age , String newNamew , String add){
        // argument constructor
        this.ID = age;
        this.name = newNamew;
        this.add = add;
    }

}
