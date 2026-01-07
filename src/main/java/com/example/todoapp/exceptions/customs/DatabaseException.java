package com.example.todoapp.exceptions.customs;

public class DatabaseException extends RuntimeException{
    public DatabaseException(String message){
        super(message);
    }
}
