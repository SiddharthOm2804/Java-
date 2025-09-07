package OOPS;

class Student {
    int rollno;
    String Student_Name;
}
public class Main{
    public static void main(String[] args) {
        Student obj1 = new Student();
        obj1.rollno = 1;
        obj1.Student_Name = "Siddharth";
        System.out.println(obj1.rollno);
        System.out.println(obj1.Student_Name);

        Student obj2 = new Student();
        obj2.rollno = 2;
        obj2.Student_Name = "Kanha";
        System.out.println(obj2.rollno);
        System.out.println(obj2.Student_Name);
    }
}
