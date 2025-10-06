package com.example.edu_tech.exception;


public class UserNotFoundException extends  RuntimeException{

    public UserNotFoundException(String message){

        super(message);
    }

}
