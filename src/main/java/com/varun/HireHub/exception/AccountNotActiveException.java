package com.varun.HireHub.exception;

public class AccountNotActiveException extends RuntimeException{

    public AccountNotActiveException(String message)
    {
        super(message);
    }
}
