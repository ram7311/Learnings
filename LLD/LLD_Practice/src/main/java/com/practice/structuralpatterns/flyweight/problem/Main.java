package com.practice.structuralpatterns.flyweight.problem;

public class Main {
    public static void main(String[] args) {

        Coffee coffee1 = new Coffee("latte", "M", "T3");
        coffee1.serve();

        Coffee coffee2 = new Coffee("latte", "L", "T4");
        coffee2.serve();
        // .. If I have to serve 10k latte coffee's, so total 10k objects will be created. now check the solution
    }
}
