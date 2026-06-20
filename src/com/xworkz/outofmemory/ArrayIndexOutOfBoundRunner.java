package com.xworkz.outofmemory;

import java.util.InputMismatchException;
import java.util.Scanner;

public class ArrayIndexOutOfBoundRunner {
    public static void main(String[] args) {
        System.out.println("Main started");
        try {
//            String[] s = new String[4];
//            s[4] = "r";
//
//            String name=null;
//            System.out.println(name.hashCode());

            System.out.println("Enter the number only:");
            Scanner sc=new Scanner(System.in);
            sc.nextInt();



        } catch (ArrayIndexOutOfBoundsException a) {       //(Exception e)---> Exception can handle any type of exception bcz it is a parent class of all exception
            System.out.println("Array range is exceeded!!!");
        } catch (NullPointerException e) {
            System.out.println("Null pointer exception handled!!");
        } catch (Exception e) {
            System.out.println("I'll handle everything");
        }
        System.out.println("Main ended");



        //OR WE CAN USE
        //catch(Exception e){
        // System.out.println("I'll handle everything");


    }
}
