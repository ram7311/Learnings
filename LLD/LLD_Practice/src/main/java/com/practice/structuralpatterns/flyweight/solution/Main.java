package com.practice.structuralpatterns.flyweight.solution;


public class Main {
    public static void main(String[] args) {

        Coffee coffee1 = CoffeeFactory.getCoffee("latte" );
        coffee1.serve("M", "T3");

        Coffee coffee2 = CoffeeFactory.getCoffee("latte" );
        coffee2.serve("L", "T4");

        System.out.println(coffee1 + "\n"+coffee2);
        // .. If I have to serve 10k latte coffee's, so total 10k objects will be created. but here only 1 object will be created and reused same object
    }
}
