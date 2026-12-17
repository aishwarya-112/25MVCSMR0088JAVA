package week4.programs;

class Srikanth{
    int asset(){
        return 300000;
    }

}

class Aish extends Srikanth{
    int asset(){
        return 600000;
    }

}

public class AssetEx {
    public static void main(String[] args) {
        Srikanth obj = new Srikanth();
        System.out.println( obj.asset());

        Aish obj1 = new Aish();
        System.out.println(obj1.asset());

    }

}
