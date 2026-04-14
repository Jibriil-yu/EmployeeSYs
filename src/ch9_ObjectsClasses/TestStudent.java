package ch9_ObjectsClasses;

public class TestStudent {
    public static void main(String[] args) {
        Student std1 = new Student();
        std1.ID = 1004;
        std1.name = "Jibriil Yusuf";
        std1.add = "Karaan";

        System.out.printf(" Student1 Details: \n " + std1.ID + " \n " +
                std1.name +" \n " + std1.add + " \n ");

        System.out.printf("----------------------- \n ");

        Student std2 = new Student(1005 , "Cali xasan" , "Hodan");

        System.out.printf("Student2 Details: \n " + std2.ID + " \n " +
                std2.name +" \n " + std2.add);
    }
}
