package com.xworkz.library.exception;


//custom checked exception ---> same as unchecked exception
public class UpdatedTotalBooksNotFoundException extends Exception {
    public UpdatedTotalBooksNotFoundException(String s) {
        super(s);
    }
}
