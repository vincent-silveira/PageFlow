package com.project.page.flow.exception.custom;

public class CollectionNotFoundException extends RuntimeException{

    public CollectionNotFoundException(String message){
        super(message);
    }
}
