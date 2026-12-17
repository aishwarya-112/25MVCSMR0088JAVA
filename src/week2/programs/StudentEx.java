package week2.programs;
class Student{
    String name;
    int id;

    public Student(String name, int id) {
        this.name = name;
        this.id = id;
        System.out.println("student name "+this.name+" and roll no is "+this.id);
    }
}
public class StudentEx {
    public static void main(String[] args) {
        Student obj=new Student("aishu",88);
        System.out.println(obj.id);
        System.out.println(obj.name);

    }
}
