package week4.programs;

class Granny{
    void chubby(){
        System.out.println("so cute");
    }
}
class mom extends Granny{

}
class daughter extends mom{
    void engineer(){
        System.out.println("I'm pursuing btech");
    }

}

public class FamilyEx {
    public static void main(String[] args) {
//        daughter obj = new daughter();
//        obj.chubby();
//        obj.engineer();
        Granny obj = new Granny();
        obj.chubby();

    }
}
