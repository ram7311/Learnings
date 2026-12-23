package my.coding.challenges;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class Challenges1 {

    public static void main(String[] args){
        challengesList();
    }

    public static void challengesList(){

        System.out.println("challengesList");

/*
Challenge-1 Find frequency of numbers
Input:  1,2,3,4,4,5,6,7,7,51,2,4
Output: 1-1,2-2,3-1,4-3,5-1,6-1,7-2,51-1
*/
        Map<Integer, Integer> map=new HashMap<>();
        int [] input1 = {1,2,3,4,4,5,6,7,7,51,2,4,9,9,9,9};
        for (int i=0;i<input1.length;i++){
            int count1=0;
            for (int j=0;j< input1.length;j++){
                if (input1[i]==input1[j]){
                    count1++;
                }
            }
            map.put(input1[i],count1);
        }
        System.out.println(map.entrySet());

/*
Challenge-2 Find frequency of numbers using single for loop
Input:  1,2,3,4,4,5,6,7,7,51,2,4
Output: 1-1,2-2,3-1,4-3,5-1,6-1,7-2,51-1
*/
        int[] input2 = {1,2,3,4,4,5,6,7,7,51,2,4,9,9,9,9};
        HashMap<Integer,Integer> map2 = new HashMap<>();
        for (int in2:input2){
            if(!map2.containsKey(in2))
                map2.put(in2,1);
            else
                map2.replace(in2,map2.get(in2)+1);
        }
        System.out.println(map2.entrySet());
        System.out.println();

/*
Challenge-3 Reverse an Array in the array variable itself
Input:  1,2,3,4
Output: 4,3,2,1
*/
        int[] input3 = {1,2,3,4,5};
        int lastIndex = input3.length-1;
        for (int i=0;i< input3.length/2 ;i++){

            int temp = input3[i];
            input3[i] = input3[lastIndex-i];
            input3[lastIndex-i]=temp;

        }
        System.out.println(Arrays.toString(input3));

/*
Challenge-4 Recursion means calling a function itself.

*/
    }
}
