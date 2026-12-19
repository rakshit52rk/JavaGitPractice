package com.rakshit.javagitpractice.constructors;

public class ConstructorExample {
    // Chaining constructor and calling them through this keyword
    public static void main(String [] args){
        Bank s1 = new Bank();
        System.out.println("Name of accountHolder : "+s1.accountHolderName);
        System.out.println("Acoount Number : "+s1.accountNumber);
        System.out.println("City in which bank is present : "+s1.city);
    }
}
// Practicing constructor chaining using this() keyword
class Bank {
    String accountHolderName;
    int accountNumber;
    String city;
    Bank(){
        this("Rakshit");
        System.out.println("first Bank Constructor");
    }
    Bank(String accountHolderName){
        this(accountHolderName,12345);
        System.out.println("second bank Constructor");
    }
    Bank(String accountHolderName, int accountNumber){
        this( accountHolderName,accountNumber,"Hyderabad");
        System.out.println("third bank Constructor");
    }
    Bank(String accountHolderName, int accountNumber, String city){
        this.accountHolderName=accountHolderName;
        this.accountNumber=accountNumber;
        this.city=city;
        System.out.println("Its done");
    }
}