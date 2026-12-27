package com.rakshit.javagitpractice.practice;
class Custom extends RuntimeException {
    public Custom(String message) {
        super(message);
    }
}
public class Practice {
    public static void main(String[] args) {
        int x = 6;
        if (x < 10) {
            throw new Custom("Cannot be done as number is less than 10");
        }
    }
}
