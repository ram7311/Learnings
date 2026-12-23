package com.practice.behaviouralPatterns.mediator;

public class Main {
    public static void main(String[] args) {

        ConcreteMediator mediator = new ConcreteMediator();

        ObjectA a = new ObjectA(mediator);
        ObjectB b = new ObjectB(mediator);

        mediator.setA(a);
        mediator.setB(b);

        a.doSomething();

    }
}
