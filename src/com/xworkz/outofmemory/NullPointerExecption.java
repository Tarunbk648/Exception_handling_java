package com.xworkz.outofmemory;

public class NullPointerExecption {
    public static void main(String[] args) {
        System.out.println("Main Started!!!");
        try {
            String[] name = null;
            name[1] = "a";   //trying a declare and initialize a value to the name[1] --> but it is already null
        } catch (NullPointerException e) {
            System.out.println("Please Initialize a Object to the String[] name ");

        }
        System.out.println("Mian ended!!!");
    }
    }



    //String[] name=new String[1];
    //name[1]="a";        //Giving a size as String[1]---> that is name[0] so trying to access the name[1] it shows the ArrayIndexOutOfBoundsException Exeception
    // System.out.println(name[1]);
