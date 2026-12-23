package my.coding.generics;

import java.util.Arrays;
import java.util.List;

public class Test {

    public static void main(String[] args) {
        Printer<Integer> integerPrinter = new Printer<>(21);
        integerPrinter.print();

        Printer<String> stringPrinter = new Printer<>("Hello");
        stringPrinter.print();

        Printer<Character> charPrinter = new Printer<>('A');
        charPrinter.print();

        Temp<Cat> cat = new Temp<>(new Cat());
        cat.childEat();

        Temp<Dog> dog = new Temp<>(new Dog());
        dog.childEat();


        run(1,2,3,4,5);
        System.out.println(shout(10, 98.999));

        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);


        printList(list);



    }

    // generics can be used on methods also

    public static <T, G,RK,RAM,rom> void run(T var1, G var2, RK var3, RAM var4, rom var5) {
        System.out.println(var1+" "+var5);
    }

    public static <T, V> T shout(T var1, V var2) {
        return var1;
    }


    // ? wildcard is nothing but unknown type


    public static void printList(List<?> list) {

        list.forEach(System.out::print);

    }
}

    /*
T is meant to be a Type
E is meant to be an Element (List<E>: a list of Elements)
K is Key (in a Map<K,V>)
V is Value (as a return value or mapped value)

}*/
