package com.rakshit.javagitpractice.abstraction;

// Abstract methods in abstract classes
public class AbstractClassExample {
    public static void main(String [] args){
        UpiPayment p= new UpiPayment();
        Payment p1= new UpiPayment();
        p1.pay();
        p.scanQrCode();
    }
}
abstract class Payment{
    abstract void pay();
}
class UpiPayment extends Payment {
   public void scanQrCode(){
        System.out.println("Start scanning the qr code ");
    }
    @Override
    void pay(){
        System.out.println("Payment is initiated ");
    }
}
class CardPayment extends Payment {
    void pay(){
        System.out.println("Payment is done through card ");
    }
}