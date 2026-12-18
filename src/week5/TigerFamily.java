package week5;

class Sherni{
    void eatingGame(){
        System.out.println("Sherni won");
    }

}
class PuliBidda extends Sherni{
    void eatingGame(){
        System.out.println("PuliBidda won");
    }

}
class PuliChinnaBidda extends Sherni {
    void eatingGame() {
        System.out.println("PuliChinnaBidda won");
    }
}
public class TigerFamily {
    public static void main(String[] args) {
        Sherni obj=new PuliChinnaBidda();
        obj.eatingGame();
    }
}
