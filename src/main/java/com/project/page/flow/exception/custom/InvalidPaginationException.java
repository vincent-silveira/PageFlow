package com.project.page.flow.exception.custom;

public class InvalidPaginationException extends RuntimeException{

    public InvalidPaginationException(String message){
        super(message);
    }

}
