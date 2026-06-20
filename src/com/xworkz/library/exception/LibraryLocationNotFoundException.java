package com.xworkz.library.exception;

public class LibraryLocationNotFoundException extends RuntimeException {
    public LibraryLocationNotFoundException(String errormessage) {
        super(errormessage);
    }
}
