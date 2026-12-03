package com.example;

public class Main {
    public static void main(String[] args) {
        Calculator c = new Calculator();
        System.out.println("2 + 3 = " + c.add(2, 3));
        System.out.println("17 prime? " + c.isPrime(17));
    }
}
