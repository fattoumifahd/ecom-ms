package com.example.identityms.exception;

public class AuthenticationException extends RuntimeException {
    public AuthenticationException(String message) {
        super(message);
    }
    public AuthenticationException() {
        super("Email or password is incorrect !");
    }
}
