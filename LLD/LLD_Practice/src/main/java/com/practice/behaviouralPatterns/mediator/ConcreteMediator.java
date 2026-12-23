package com.practice.behaviouralPatterns.mediator;
//👉 All logic lives here
//👉 Objects don’t know about each other
public class ConcreteMediator implements Mediator{

    private ObjectA a;
    private ObjectB b;

    public void setA(ObjectA a) {
        this.a = a;
    }

    public void setB(ObjectB b) {
        this.b = b;
    }

    @Override
    public void execute(String event) {
        if(event.equals("A_EVENT")){
            b.doIt();
        }
    }
}