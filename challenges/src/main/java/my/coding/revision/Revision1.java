package my.coding.revision;

import java.util.*;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class Revision1 {

    public static void main(String[] args) {


        /*
Challenge-1 Find frequency of numbers
Input:  1,2,3,4,4,5,6,7,7,51,2,4
Output: 1-1,2-2,3-1,4-3,5-1,6-1,7-2,51-1
*/
        int[] a1 = {1,2,3,4,4,5,6,7,7,51,2,4};
        Map<Integer,Integer> m1 = new HashMap<>();
        for (int i : a1){
            m1.put(i, m1.getOrDefault(i,0)+1);
        }
        System.out.println(m1);



        Arrays.stream(a1).boxed().map(i->m1.put(i,m1.getOrDefault(i,0)+1));

        Arrays.stream(a1).boxed().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(m1);


/*
Challenge-3 Reverse an Array in the array variable itself
Input:  1,2,3,4
Output: 4,3,2,1
*/

        int[] a2 = {1,2,3,4}; // 4, 3, 2,1

        int n = a2.length-1;
        for(int i =0; i < a2.length/2; i++){

            int last = a2[n-i];
            a2[n-i] = a2[i];
            a2[i] = last;

        }
        System.out.println(Arrays.toString(a2));





















    }
}
