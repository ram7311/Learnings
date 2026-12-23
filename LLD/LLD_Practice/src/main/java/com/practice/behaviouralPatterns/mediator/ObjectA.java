package com.practice.behaviouralPatterns.mediator;

public class ObjectA extends Component{

    // private ObjectB b; why i need b here to call its methods
    public ObjectA(Mediator mediator) {
        super(mediator);
    }

    public void doSomething(){
        System.out.println("A did something");
        // here i wanna call b.doIt(); so
        mediator.execute("A_EVENT");
    }
}
