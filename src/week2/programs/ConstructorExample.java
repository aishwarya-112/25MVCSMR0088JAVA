package week2.programs;
class Baby{
    String name;

    Baby(String name){
        this.name=name;
    }
}

public class ConstructorExample {
    public static void main(String[] args) {
        Baby obj=new Baby("aishu");
        System.out.println(obj.name);
    }
}

/*
constructor:

It is a special type of method(but not a method)no return type
NAme should be same as class
It is used to initialize an object
It is called when an object is created
 */