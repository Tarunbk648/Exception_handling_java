package com.xworkz.outofmemory;

public class StackOverFlowErrorDemo {
    public static void main(String[] args) {
        System.out.println("Main started!!");
         try{
             data();

         }catch(StackOverflowError e){
             System.out.println("Stack overflow error caught");
         }
        System.out.println("Main ended!!!");

    }

    public static void data(){
        data();
    }


    //Calling the another method each other when the main runs! (Occur stack overflowerror using method)




    //Using a constructor
//    public StackOverFlowErrorDemo(){
//        this(7);
//
//
//    }
//
//    public  StackOverFlowErrorDemo(int id){
//        this();
//
//    }
}


//In constructor-----> The compiler automatically compiles wheather the two constructor is calling recursively with each other and throws recursive construction calling  using a this() keyword in the console.
// In method-----> The compiler only checks wheather the methods exists or not and syntax correct or wrong then starts the execution by calling the one method inside a another method when the stack is full it throws an StackOverflowError in the console.

// Constructor recursion -> Detected by compiler -> Compile-time error.
// Method recursion -> Detected by JVM at runtime -> StackOverflowError.