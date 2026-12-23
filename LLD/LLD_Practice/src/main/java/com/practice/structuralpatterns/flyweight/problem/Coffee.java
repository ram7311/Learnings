package com.practice.structuralpatterns.flyweight.problem;

public class Coffee {

    String type; // latte, cappuccino, Espresso
    String size; // S M L
    String tableNo; // bunch of tables like T1 to T100

    public Coffee(String type, String size, String tableNo) {
        this.type = type;
        this.size = size;
        this.tableNo = tableNo;
    }

    public void serve() {
        System.out.println("Serving " + type + " coffee, Size: " + size + ", Table: " + tableNo);
    }
}
