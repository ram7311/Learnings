package com.now.feignclient;

public class Test {

    int i = 1000;
    static char c='A';
    String name="Ramana";

    public static void main(String[] args){

        addition(2,3);
        Test obj = new Test();
        System.out.println(obj);
        obj.addition3(2,3,4);
        System.out.println("sub is "+subtraction(10,5));
        System.out.println(c);
        System.out.println(obj.i);

    }
    public static void addition(int a, int b){

       int sum = a+b;
        System.out.println("addition of 2 is : "+sum);

    }
    public void addition3(int a, int b, int c){

        int sum = a+b+c;
        System.out.println("addition of 3 is : "+sum);

    }
    public static int subtraction(int a, int b){

        return a-b;

    }

}
