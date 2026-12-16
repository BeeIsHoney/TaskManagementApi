package org.example.testmanagementapi.exception;

public class ProjectHasTaskException extends RuntimeException {
    public ProjectHasTaskException(String message) {
        super(message);
    }
}
