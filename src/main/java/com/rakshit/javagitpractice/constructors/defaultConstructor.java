package com.rakshit.javagitpractice.constructors;
// Demonstration of constructors and constructor overloading
public class defaultConstructor {
    public static void main(String[] args) {
        // Creating an object using the no-argument constructor
        mobilePhone p = new mobilePhone();

        // Calling the method using the object
        p.displayDetails();

        System.out.println("----------------------");

        // Creating another object using the parameterized constructor
        mobilePhone p1 = new mobilePhone("Motorola", 27500, 128);

        // Displaying the initialized values of the second object
        p1.displayDetails();
    }
}

class mobilePhone {

    // Instance variables:
    // These variables belong to each object of the mobilePhone class.
    String brand;
    int price;
    int storage;

    // Instance method to display mobile phone details
    public void displayDetails() {
        System.out.println("Brand : " + brand);
        System.out.println("Price : " + price);
        System.out.println("Storage : " + storage);
    }

    // No-argument constructor:
    // It is explicitly created by the programmer.
    // It does not accept any parameters.
    mobilePhone() {
        System.out.println("No-argument constructor called");
    }

    // Parameterized constructor:
    // It accepts three parameters to initialize instance variables.
    mobilePhone(String brand, int price, int storage) {

        // 'this' keyword refers to the current object.
        // this.brand refers to the instance variable.
        // brand refers to the constructor parameter.
        this.brand = brand;
        this.price = price;
        this.storage = storage;
    }
}
//Once we declare any constructor ourselves,
//    Java does not automatically provide a default constructor.
