package com.xworkz.library.exception;

//unchecked exception

public class LibraryIdNotFoundException extends RuntimeException {
    public LibraryIdNotFoundException(String errormessage){
        super(errormessage);
    }
}
