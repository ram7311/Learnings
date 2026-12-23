package com.practice.structuralpatterns.flyweight.solution;

/*
public class Coffee {
here we have to find out what are
intrinsic -- > shared( lets say coffee type may be same for few orders, 10k latte orders so its flyweight object)
Extrinsic --> unique(passed at run time size, tableNo)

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
*/

public class Coffee {

    private String type;

    public Coffee(String type) {
        this.type = type;
    }

    public void serve(String size, String tableNo) {
        System.out.println("Serving " + type + " coffee, Size: " + size + ", Table: " + tableNo);
    }
}
