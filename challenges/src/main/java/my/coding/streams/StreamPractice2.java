package my.coding.streams;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;
import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

public class StreamPractice2 {

    public static void main(String[] args) {
        System.out.println("1) Given a list of integers, separate odd and even numbers?");

        List<Integer>  integerList = Arrays.asList(1,2,3,4,5,6,7,8,9,10);
        Map<Boolean, List<Integer>> evenOddNums=integerList.stream().collect(Collectors.partitioningBy(i->i%2==0));
        evenOddNums.forEach((key, value) -> {
            if (key) {
                System.out.println("Even numbers");
            } else {
                System.out.println("Odd numbers");
            }
            value.forEach(System.out::println);
        });

        System.out.println("2) How do you remove duplicate elements from a list using Java 8 streams?");

        List<String> duplicates = Arrays.asList("Ram","Sam","Hari","Sundhar","Jabbar Travels","Sam");
        List<String> uniqueString= duplicates.stream().distinct().toList();
        System.out.println(uniqueString);

        System.out.println("3) How do you find frequency of each character in a string using Java 8 streams?");

        //Function.identity() returns same input which passed to its argument, it takes the input and return it.

        String occ = "hi how hehe";
        occ.chars().forEach(System.out::println); // chars convert char into ascii number
        Map<Character,Long> occurrence = occ.chars().filter(i->(char)i!=' ').mapToObj(c -> (char)c).collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        //occurrence.remove(' ');
        System.out.println(occurrence);

        System.out.println("4) How do you find frequency of each element in an array or a list?");

        List<String> list = Arrays.asList("Ram","Sam","Hari","Sunitha","Jabbar Travels","Sam","Hari");
        list.stream().collect(Collectors.groupingBy(i->i, Collectors.counting())).entrySet().forEach(o->{
            System.out.print(o+" ");
        });

        System.out.println("5) How do you sort the given list of decimals in reverse order?");

        List<Double> decimalList = Arrays.asList(12.45, 23.58, 17.13, 42.89, 33.78, 71.85, 56.98, 21.12);

        decimalList.stream().sorted(Comparator.reverseOrder()).toList().forEach(System.out::println);

        System.out.println("6) Given a list of strings, join the strings with ‘[‘ as prefix, ‘]’ as suffix and ‘,’ as delimiter?");

        List<String> listOfStrings = Arrays.asList("Facebook", "Twitter", "YouTube", "WhatsApp", "LinkedIn");

        String joinedString = listOfStrings.stream().collect(Collectors.joining(",","[","]"));
        System.out.println(joinedString);

        System.out.println("7) From the given list of integers, print the numbers which are multiples of 5?");

        List<Integer> listOfIntegers = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        List<Integer> list2 = listOfIntegers.stream().filter(i->i%5==0).toList();
        System.out.println(list2);

        System.out.println("8) Given a list of integers, find maximum and minimum of those numbers?");

        List<Integer> listOfIntegers2 = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        Optional<Integer> integerOptional = listOfIntegers2.stream().min(Comparator.comparing(Function.identity()));
        System.out.println("min -->"+integerOptional.get());
        int int2 = Collections.max(listOfIntegers2);
        System.out.println("max -->"+int2);

        System.out.println("9) How do you merge two unsorted arrays into single sorted array using Java 8 streams?");

        int[] a = new int[] {4, 2, 7, 1};

        int[] b = new int[] {8, 3, 9, 5};

        int[] ab=IntStream.concat(Arrays.stream(a),Arrays.stream(b)).sorted().toArray();
        System.out.println(Arrays.toString(ab));

        System.out.println("11) How do you get three maximum numbers and three minimum numbers from the given list of integers?");

        List<Integer> listOfIntegers3 = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);
        System.out.println("----------Maximum numbers-----------");

        listOfIntegers3.stream().sorted(Comparator.reverseOrder()).limit(3).forEach(System.out::println);

        System.out.println("----------Minimum numbers-----------");
        listOfIntegers3.stream().sorted().limit(3).forEach(System.out::println);

        System.out.println("12) Java 8 program to check if two strings are anagrams or not?");

        String s1 = "RaceCar";
        String s2 = "CarRace";

        s1 = Arrays.stream(s1.split("")).map(i->i.toLowerCase()).sorted().collect(Collectors.joining());
        s2 = Stream.of(s2.split("")).map(String::toLowerCase).sorted().collect(Collectors.joining());

        if(s1.equals(s2))
            System.out.println("Its Anagram");
        else
            System.out.println("Not Anagram");


        System.out.println("13) Find sum of all digits of a number in Java 8?");

        int i = 15623;

        int sum = Stream.of(String.valueOf(i).split("")).mapToInt(Integer::parseInt).sum();
        int sum1 = Arrays.stream(String.valueOf(i).split("")).mapToInt(Integer::parseInt).sum();
        System.out.println(sum);
        System.out.println(sum1);

        System.out.println("14) Find second largest number in an integer array?");

        List<Integer> listOfIntegers4 = Arrays.asList(45, 12, 56, 15, 24, 75, 31, 89);

        Optional<Integer> second = listOfIntegers4.stream().sorted(Comparator.reverseOrder()).skip(1).findFirst();
        second.ifPresent(System.out::println);

        System.out.println("15) Given a list of strings, sort them according to increasing order of their length?");

        List<String> listOfStrings5 = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");
        listOfStrings5.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);

        System.out.println("16) Given an integer array, find sum and average of all elements?");

        int[] a2 = new int[] {45, 12, 56, 15, 24, 75, 31, 89};

        int sum3 = Arrays.stream(a2).sum();
        System.out.println("sum3---->"+sum3);

        OptionalDouble avgdouble = Arrays.stream(a2).average();
        avgdouble.ifPresent(System.out::println);

        System.out.println("17) How do you find common elements between two arrays?");

        List<Integer> clist1 = Arrays.asList(71, 21, 34, 89, 56, 28);

        List<Integer> clist2 = Arrays.asList(12, 56, 17, 21, 94, 34);

        clist1.stream().filter(clist2::contains).forEach(System.out::println);

        System.out.println("18) Reverse each word of a string using Java 8 streams?");

        String str = "Java Concept Of The Day";

        str = Stream.of(str.split(" ")).map(k->new StringBuffer(k).reverse()).collect(Collectors.joining(" "));
        System.out.println(str);

        System.out.println("19) How do you find sum of first 10 natural numbers?");

        int sums= IntStream.range(1,11).sum(); // last digit 11 excluded in range
        System.out.println(sums);


        System.out.println("20) Reverse an integer array");
        int[] array = new int[] {5, 1, 7, 3, 9, 6};

        int[] outArray = IntStream.rangeClosed(1,array.length).map(u->array[array.length-u]).toArray();// range closed start,end inclusive
        System.out.println(Arrays.toString(outArray));

        System.out.println("21) Print first 10 even numbers");

        IntStream.rangeClosed(1,10).filter(f->f%2==0).forEach(System.out::println);

        System.out.println("22) How do you find the most repeated element in an array?");

        List<String> listOfStrings6 = Arrays.asList("Pen", "Eraser", "Note Book", "Pen", "Pencil", "Pen", "Note Book", "Pencil");

        Optional<Map.Entry<String,Long>> mm = listOfStrings6.stream().collect(Collectors.groupingBy(Function.identity(),Collectors.counting())).entrySet().stream().max(Map.Entry.comparingByValue());
        System.out.println(mm);

        System.out.println("23) Palindrome program using Java 8 streams");

        String str2 = "ROTATOR";

        OptionalInt in = IntStream.range(0,str2.length()/2).filter(ip-> str2.charAt(ip)==str2.charAt(str2.length()-1)).findAny();

        if(in.isPresent()) {
            System.out.println("Palindrome "+in.getAsInt());
        } else
            System.out.println("Not Palindrome "+in.getAsInt());

        System.out.println("24) Given a list of strings, find out those strings which start with a number?");

        List<String> listOfStrings7 = Arrays.asList("One", "2wo", "3hree", "Four", "5ive", "Six");

        List<String> listo = listOfStrings7.stream().filter(iu->Character.isDigit(iu.charAt(0))).toList();
        System.out.println(listo);

        System.out.println("25) How do you extract duplicate elements from an array?");

        List<Integer> listOfIntegers8 = Arrays.asList(111, 222, 333, 111, 555, 333, 777, 222);

        HashMap<Integer, Integer> map = new HashMap<>();
        listOfIntegers8.stream().map(ik->map.put(ik,map.getOrDefault(ik,0)+1)).toList();//toList() is important if not map will be empty
        System.out.println(map);

        listOfIntegers8.stream().filter(pl->map.get(pl)>1).distinct().forEach(System.out::println);

        HashSet<Integer> set = new HashSet<>();

        listOfIntegers8.stream().filter(st->set.add(st)).collect(Collectors.toSet()); //without duplicates
        System.out.println(set);

        System.out.println("26) Print duplicate characters in a string?");
        String inputString = "Java Concept Of The Day".replaceAll(" ","").toLowerCase();

        Set<String> set3 = new HashSet<>();

        Set<String> set4 = Arrays.stream(inputString.split("")).filter(mi-> ! set3.add(mi)).collect(Collectors.toSet());
        System.out.println(set3);
        System.out.println(set4);


        System.out.println("27) Find first repeated character in a string?");

        String inputString2 = "Java Concept Of The Day".replaceAll("\\s+", "").toLowerCase();

        Map<String, Long> aat=Arrays.stream(inputString2.split("")).collect(Collectors.groupingBy(Function.identity(),LinkedHashMap::new,Collectors.counting()));
        Optional<String> ssss=aat.entrySet().stream().filter(ij->ij.getValue()>1).map(olp->olp.getKey()).findFirst();
        System.out.println(ssss.get());

        System.out.println("29) Fibonacci series");

        Stream.iterate(new int[] {0,1},f->new int[]{f[1], f[0]+f[1] }).map(fo->fo[0]).limit(10).forEach(System.out::println);

        System.out.println("30) How do you get last element of an array?");
        List<String> listOfStrings8 = Arrays.asList("One", "Two", "Three", "Four", "Five", "Six");

        Optional<String> lasty = listOfStrings8.stream().skip(listOfStrings8.size()-1).findFirst();
        lasty.ifPresent(System.out::println);

        System.out.println("32) Find the age of a person in years if the birthday has given?");


        LocalDate dob = LocalDate.of(1995,12,29);
        LocalDate today = LocalDate.now();

        System.out.println(ChronoUnit.YEARS.between(dob,today));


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

        listOfLists.stream().flatMap(l->l.stream()).forEach(System.out::println);
        List<String> listt = Arrays.asList("Geeks", "GFG", "GeeksforGeeks", "gfg");
        listt.stream().flatMap(ll->Stream.of(ll.split(""))).filter(ig->ig.equals("G")).forEach(System.out::println);


        System.out.println("Print first 10 even numbers");

        Stream.iterate(0,n->n+2).limit(10).forEach(System.out::println);

        System.out.println("Print first 10 odd numbers");

        Stream.iterate(1, n->n+2).limit(10).forEach(System.out::println);

        System.out.println();
        System.out.println();
    }
}
