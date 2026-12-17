package week3.programs.Stringtut;

import javax.xml.crypto.dsig.spec.XSLTTransformParameterSpec;

public class StringEx {
    public static void main(String[] args) {
        String s= "aishu";
        //s=s.concat("praggy");
        //
        // System.out.println(s);

        String s1="aishu";
        String s2="aishu";
        System.out.println(s1 == s2);
        System.out.println(s1.equals(s2));

        String a1="aishu";
        String a3=new String("aishu");
        System.out.println(a1 == a3);
        System.out.println(a1.equals(a3));

        String b1=new String("aishu");
        String b2=new String("aishu");
        System.out.println(b1 == b2);
        System.out.println(b1.equals(b2));


         String a= new String("aishu");
         System.out.println(s==a);

         String c= "aishu";
         System.out.println(s == c);
    }
}
/*
String is Immutable,it creates new object
2 ways to create object

1)String Literal
2)new keyword

==checks address reference
.equals checks content value

 */
