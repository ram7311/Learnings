package com.practice.interviewquestions.atm.v4;

public interface ValidationHandler {

    void setNext(ValidationHandler next);
    boolean validate();
}