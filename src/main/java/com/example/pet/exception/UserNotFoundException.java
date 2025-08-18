package com.example.pet.exception;

public class UserNotFoundException  extends RuntimeException{
    public UserNotFoundException(Integer id) {
        super  ("User with id " + id + " not found");
    }
}
