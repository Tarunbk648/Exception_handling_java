package com.xworkz.netflix.exception;


//custom unchecked Exception
public class NetflixMovieNotFoundNotFoundException extends RuntimeException {
    public NetflixMovieNotFoundNotFoundException(String s) {
        super(s);
    }
}
