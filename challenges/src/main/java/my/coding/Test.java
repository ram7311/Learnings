package my.coding;
/*
ind the First Missing Positive Integer
Problem:
Given an unsorted array, find the smallest missing positive integer.
Input: [3, 4, -1, 1]
Output: 2

Find Pairs in an Array That Sum to a Target Value
Problem:
Given an array of integers and a target sum, return all unique pairs that add up to the target.
Input: [1, 5, 7, -1, 5], Target = 6
Output: [(1, 5), (7, -1)]
*/

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class Test {
    public static void main(String[] args) {

       int[] input = {1, 5, 7, -1, 5}; // 6-7= -1
       int target = 6;

       List<Integer> list = new ArrayList<>(); // 1

       List<int[]> outlist = new ArrayList<>();
       for(int in : input ){
           if(list.contains(target-in)){
               Optional<int[]> exists = outlist.stream().filter(i->i[0]== target-in && i[1] == in).findFirst();
               if(!exists.isPresent()) {
                   outlist.add(new int[]{target - in, in});
               }
           }
           list.add(in);
       }
       outlist.stream().forEach(i->{
           System.out.println(i[0]+" -- "+i[1]);
       });

    }
}
