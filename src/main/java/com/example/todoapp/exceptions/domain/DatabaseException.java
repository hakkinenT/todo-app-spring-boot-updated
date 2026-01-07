package com.example.todoapp.exceptions.domain;

public class DatabaseException extends RuntimeException{
    public DatabaseException(String message){
        super(message);
    }
}
