package com.lns.inventory.exception;

public class InvalidCredentialsException
        extends RuntimeException {

    public InvalidCredentialsException() {

        super("Invalid username or password");
    }

}