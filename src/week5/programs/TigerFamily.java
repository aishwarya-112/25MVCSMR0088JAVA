package week5.programs;

class Sherni{

    void EatingGame(){
        System.out.println("Sherni Won");
    }
}

class PuliBidda extends Sherni{
    void EatingGame(){
        System.out.println("Puli bidda Won");
    }
}
class PuliChinnaBidda extends PuliBidda{
    void EatingGame(){
        System.out.println("Puli Chinna bidda Won");
    }
}


public class TigerFamily {
    public static void main(String[] args) {
        Sherni obj=new PuliChinnaBidda();
        obj.EatingGame();
    }
}
