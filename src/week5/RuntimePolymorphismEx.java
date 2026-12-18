package week5;

class PravalikaDad {
    void laddu() {
        System.out.println("PravalikaDad won");
    }

}

class Pravalika extends PravalikaDad {
    void laddu() {
        System.out.println("Pravalika won");
    }

    void jumka() {
        System.out.println("gold jumka");
    }

}

public class RuntimePolymorphismEx {
    public static void main(String[] args) {
        PravalikaDad obj1 = new PravalikaDad();
        Pravalika obj2 = new Pravalika();

        PravalikaDad obj = new Pravalika();
        obj.laddu();
        obj2.jumka();

    }
}
/*
PravalikaDad obj=new Pravalika();
reference            actual object
 */
