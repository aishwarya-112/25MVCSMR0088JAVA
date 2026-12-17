package week5.programs;

class AishwaryaDad{
    void laddu(){
        System.out.println("AishwaryaDad won");
    }
}

class Aishwarya extends AishwaryaDad{
    void laddu(){
        System.out.println("Aishwarya won");
    }

    void jhumka(){
        System.out.println("Jhumka");
    }

}

public class RuntimeEx {
    public static void main(String[] args) {
       Aishwarya obj1= new Aishwarya();
//        AishwaryaDad obj2= new AishwaryaDad();

        AishwaryaDad obj= new Aishwarya();
        obj.laddu();
        obj1.jhumka();


    }
}

/*
        AishwaryaDad obj= new Aishwarya();
        reference             actual object

 */