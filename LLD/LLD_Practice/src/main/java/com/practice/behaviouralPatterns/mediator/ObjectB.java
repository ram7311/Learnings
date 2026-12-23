package com.practice.behaviouralPatterns.mediator;

public class ObjectB extends Component{

    public ObjectB(Mediator mediator) {
        super(mediator);
    }

    public void doIt(){
        System.out.println("B did it");
    }
}
