package week4.programs;

class AishDad{

    int height(){
        return 5;
    }
}

class Aishu extends AishDad{
    int height(){
        return 4;
    }

}

public class InheritanceEx {
    public static void main(String[] args) {
        Aishu obj = new Aishu();
        obj.height();
        System.out.println(obj.height());
    }

}
/*
Inheritance

acquiring properties & methods from 1 class to another class

There are total 5:

1.single
2.multi level
3.hierarchial

4.java doesn't support Multiple & hybrid


 */
