package org.example.testmanagementapi.exception;

public class ProjectNotFoundException extends  RuntimeException{
    public ProjectNotFoundException(String message){
        super(message);
    }
}
