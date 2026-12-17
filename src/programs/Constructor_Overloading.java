package programs;

class Students{
    int id;
    String name;
    int age;

    //Creating 2 arguements Constructor

    Students(int i,String n){
        id =i;
        name=n;
    }

    //creating 3 arguemnets constructor
    Students(int i,String n,int a){
        id=i;
        name=n;
        age=a;
    }
    void display(){
        System.out.println(id+" "+name+" "+age);
    }
}
public class Constructor_Overloading {
    public static void main(String[] args) {
        Students obj = new Students(101,"aishu",18);
        Students obj2 = new Students(102,"pragna",19);
        obj.display();
        obj2.display();

    }
}
