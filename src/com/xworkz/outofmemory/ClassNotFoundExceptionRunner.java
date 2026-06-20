package com.xworkz.outofmemory;


public class ClassNotFoundExceptionRunner  {
        public static void main(String[] args) throws ClassNotFoundException {    //the main method will directly throws the NullPointerException to the default method so the default method will terminate the program after the start of all method
            System.out.println("Main started");
            m();
            System.out.println("Main ended");
        }

        public static void m() throws ClassNotFoundException {
            System.out.println("m method started");
            m1();
            System.out.println("m method ended");
        }

        public static void m1() throws ClassNotFoundException {
            System.out.println("m1 started");
                m2();
            System.out.println("m1 ended");
        }

        public static void m2() throws ClassNotFoundException {
            System.out.println("m2 started");
                try {
                    Class ref = Class.forName("com.xworkz.outofmemory"); //forName load the class name to the jvm
                    System.out.println("java");
                } catch (Exception e) {   //Exception can handle any kind of exception --> also called generic exception when we don't know what exception occurs
                    System.out.println("ClassCast Exception Handled (occurs on compile time)");
                }


            System.out.println("m2 ended");
        }
        }






