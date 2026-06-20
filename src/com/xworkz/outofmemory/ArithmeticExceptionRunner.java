package com.xworkz.outofmemory;

public class ArithmeticExceptionRunner {
    public static void main(String[] args) {
        System.out.println("Main starts");
        try {
            int result = 10 / 0;   //Throws ArithmeticException
            System.out.println("Result:" + result);
        } catch (ArithmeticException e) {
            System.out.println("Error: Divided by zero Errro");
        }
        finally {
            System.out.println("This clean up all the spaces");
        }
        System.out.println("Main ends");
    }
}
