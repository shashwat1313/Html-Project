class Student{
    int Rollno ;
    String StudentName;
}
public class Amit{
    public static void main(String[] args) {
        Student obj1= new Student();
        obj1.Rollno=63;
        obj1.StudentName = "Shashwat Dubey ";
        System.out.println(obj1.Rollno);
        System.out.println(obj1.StudentName);


        Student obj2= new Student();
        obj2.Rollno= 58;
        obj2.StudentName= "Shreya Dubey ";
        System.out.println(obj2.Rollno);
        System.out.println(obj2.StudentName);
    }
}