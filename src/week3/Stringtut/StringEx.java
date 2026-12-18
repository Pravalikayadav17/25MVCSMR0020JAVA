package week3.Stringtut;

public class StringEx {
    public static void main(String[] args) {
        /*String s= "pravalika";*/
        /*s=s.concat(" cheepuru");
        System.out.println(s);*/
        /*
        String a=new String("pravalika");
        System.out.println(s.equals(a));
         */
        String a=new String("pravalika");
        String b=new String("pravalika");
        System.out.println(a.equals(b));
        System.out.println(a==b);


    }
}
/*
String is immutable,it creates new object
2 ways to create object
1)String Literal
2)new keyword
==checks address reference
.equals checks content value
 */