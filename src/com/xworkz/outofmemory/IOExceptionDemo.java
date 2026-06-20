package com.xworkz.outofmemory;

import java.io.File;
import java.io.IOException;

public class IOExceptionDemo {
    public static void main(String[] args) {
        try {
            File file = new File("D:\\tarun1.pdf");
            file.createNewFile();
            System.out.println(file);
        } catch (IOException e) {
            System.out.println("File not found!!");
        }
    }
}
