package com.examly.springapp.exception;

public class ActivityLogNotFoundException extends RuntimeException {

    public ActivityLogNotFoundException(String message) {
        super(message);
    }

}