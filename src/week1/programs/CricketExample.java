package week1.programs;

class Cricket{
    int overs;

    void batting(){
        System.out.println("abhishek is batting for "+overs+" overs");
    }
}

public class CricketExample {
    public static void main(String[] args) {
        Cricket obj = new Cricket();
        obj.overs=4;

        obj.batting();

    }
}
