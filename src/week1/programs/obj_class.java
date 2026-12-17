package week1.programs;

class student{
    int roll_no = 88;
    int age = 18;

    void study(){
        System.out.println("student is studying");
    }
    void display(){
        System.out.println("student is " + age + " old");
        System.out.println("student roll no is "+ roll_no);
    }
}

public class obj_class {
    public static void main(String[] args) {
        student obj = new student();
        obj.study();
        obj.display();

    }
}
