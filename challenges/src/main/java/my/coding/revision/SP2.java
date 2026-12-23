package my.coding.revision;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class SP2 {

    public static void main(String[] args) {

/*

flatMap() V/s map():
map() transforms each element of a stream into another object, resulting in a stream of the same size as the input. It’s used for one-to-one transformations.
flatMap() transforms each element of a stream into zero or more elements, potentially changing the size of the stream. It’s used for one-to-many transformations and flattening nested structures.

*/

        System.out.println("..............flatMap ............");

        List<List<String>> listOfLists = Arrays.asList(
                Arrays.asList("Geeks", "For"),
                Arrays.asList("GeeksForGeeks", "A computer portal"),
                Arrays.asList("Java", "Programming")
        );


        List<String> lll= listOfLists.stream().flatMap(i->i.stream()).toList();
        System.out.println(lll);
        List<String> listt = Arrays.asList("Geeks", "GFG", "GeeksforGeeks", "gfg");
        listt.stream().flatMap(l->Stream.of(l.split(""))).filter(i->i.equals("G")).forEach(System.out::println);

        System.out.println("Print first 10 even numbers");

        Stream.iterate(0, n->n+2).limit(5).forEach(System.out::println);

        System.out.println("Print first 10 odd numbers");

        Stream.iterate(1, n->n+2).limit(100000).forEach(System.out::println);




























        System.out.println();
        System.out.println();
    }
}
