package week2;

import java.sql.SQLOutput;

class Bank{
    int amount;

    void deposit(int a){
        this.amount=a;
    }
    void withdraw(int a){
        if(a<=amount){
            amount=amount-a;
            System.out.println("Withdraw successfull");
        }
        else{
            System.out.println("Insufficient balance");
        }
    }
    void checkbalance(){
        System.out.println(amount);
    }

}
public class BankExample {
    public static void main(String[] args) {
        Bank obj = new Bank();
        obj.deposit(1000);
        obj.checkbalance();
        obj.withdraw(300);
        obj.checkbalance();
    }
}
