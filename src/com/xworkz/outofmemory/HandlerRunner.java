package com.xworkz.outofmemory;

import java.util.Scanner;

public class HandlerRunner {
    public static void main(String[] args) {    //the main method will directly throws the NullPointerException to the default method so the default method will terminate the program after the start of all method
        System.out.println("Main started");
        m();
        System.out.println("Main ended");
    }

    public static void m() {
        System.out.println("m method started");
        m1();
        System.out.println("m method ended");
    }

    public static void m1() {
        System.out.println("m1 started");
        m2();
        System.out.println("m1 ended");
    }

    public static void m2(){
        System.out.println("m2 started");
        Scanner sc = null;
        try {
         sc= new Scanner(System.in);
            System.out.println("Enter the number only");
            sc.nextInt();
            String name = null;
            System.out.println((name.hashCode()));
        } catch (Exception e) {

        }
        finally {
            System.out.println("Closing Scanner successfully");
            sc.close();         //wheather the exception occurs or not the finally block will close the costly resource!
        }
        System.out.println("m2 ended");
    }


                     /*
                     catch(NullPointerException e){
                      e.PrintStackTrace ---> will prints the description about the exception
                     */

}
