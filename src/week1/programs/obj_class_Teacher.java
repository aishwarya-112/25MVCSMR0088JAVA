package week1.programs;
class teacher{
    String name;
    int age;

    void teaching(){
        System.out.println("Teacher is teaching");
    }
    void display(){
        System.out.println("name of teacher is "+ name);
        System.out.println("teacher age is "+age+" old");
    }
}


public class obj_class_Teacher {
    public static void main(String[] args) {
        teacher obj = new teacher();
        obj.name="aishu";
        obj.age=18;
        obj.teaching();
        obj.display();
    }
}
