package com.cvr.studentmgmtapp.exceptions;


public class CourseNotFoundException extends RuntimeException {
    public CourseNotFoundException(String message) {
        super(message);

    }

}