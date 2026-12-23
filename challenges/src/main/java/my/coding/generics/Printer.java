package my.coding.generics;

/*

Java Generics is a powerful addition to the Java language because it makes the programmer’s job easier and less error-prone.

 Assume that if you have a IntegerPrinter class which having one int variable , print method
 i will call that print method by passing integer via constructor, what
 if i want to do same to String, double , float, char each general approach is i have to create individual classes
 Solution is generics like below we can pass any type here from Test class
*/

public class Printer<T> {

    T print;

    public Printer(T print){
        this.print = print;
    }
    public void print(){
        System.out.println("Value of print is : "+print);
    }

}
