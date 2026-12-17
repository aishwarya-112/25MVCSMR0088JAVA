package week4.programs;

class Mother{
    int height(){
        return 5;
    }
    void display(){
        System.out.println("I'm mother");
    }
}

class Nani extends Mother{
    int height(){
        return 6;
    }
    void displaySon(){
        System.out.println("I'm brother of Dimpu");

    }
}

class Dimpu extends Mother{
    void displayDaughter(){
        System.out.println("I'm a potti noodles for nani");
        System.out.println("I'm daughter of Teddy bear");
    }
}

public class HierarEx {
    public static void main(String[] args) {

        Dimpu obj = new Dimpu();
        System.out.println(obj.height());

        Nani obj1 = new Nani();
        System.out.println(obj1.height());

        obj.display();

        obj.displayDaughter();
        obj1.displaySon();

    }
}
