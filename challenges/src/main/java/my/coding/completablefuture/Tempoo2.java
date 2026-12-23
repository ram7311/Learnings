package my.coding.completablefuture;

import java.util.*;

public class Tempoo2 {
    public static void main(String[] args) {

       // System.out.println(scoreOfString("Hello"));
       // System.out.println(defangIPaddr("1.1.1.1"));
       // System.out.println(finalValueAfterOperations(new String[]{"X++","++X","--X","X--"}));
       // System.out.println(findPermutationDifference("abc", "bac"));

       // String[] words = {"abc","bcd","aaaa","cbc"};
       // System.out.println(findWordsContaining(words,'c'));

/*        String[] bank1 = {"011001","000000","010100","001000"};
        String[] bank2 = {"000","111","000"};
        System.out.println(numberOfBeams(bank2));
        */
        //int[] ar = {0,2,1,5,3,4};
        //System.out.println(Arrays.toString(buildArray(ar)));

        //int[] array = {1,2,3};
        //System.out.println(Arrays.toString(getConcatenation(array)));

        //int[] arrr = {1,1,1,1};
        //System.out.println(numIdenticalPairs(arrr));
/*

        int[] arrr1 = {1,2,3,4};
        int[] arrr2 = {3,6,9,21};
        System.out.println(minimumOperations(arrr2));
*/

        //System.out.println(isHappy(19));

       // System.out.println(isIsomorphic("egg","adf"));
        int[] arrr4 = {1,2,3,4};
        System.out.println(containsDuplicate(arrr4));




    }
/*
You are given a string s. The score of a string is defined as the sum of the absolute difference between the ASCII values of adjacent characters.
Input: s = "hello"
Output: 13
Explanation:
The ASCII values of the characters in s are: 'h' = 104, 'e' = 101, 'l' = 108, 'o' = 111. So, the score of s would be |104 - 101| + |101 - 108| + |108 - 108| + |108 - 111| = 3 + 7 + 0 + 3 = 13.

    */
    public static int scoreOfString(String s) {

        String sin = s.toLowerCase();

        int sum = 0;
        for(int i =0; i<sin.length()-1; i++){
            if ((int)sin.charAt(i)>(int)sin.charAt(i+1)) {
                sum += (int) sin.charAt(i) - (int) sin.charAt(i + 1);
            }
            else {
                sum += (int) sin.charAt(i+1) - (int) sin.charAt(i);
            }
        }
        return sum;
    }


    public static int scoreOfStringBest(String s) {
        int sum=0;
        for(int i=0; i<s.length()-1; i++){
            sum += Math.abs(s.charAt(i)-s.charAt(i+1));
        }
        return sum;
    }

    /*
Given a valid (IPv4) IP address, return a defanged version of that IP address.
A defanged IP address replaces every period "." with "[.]".
Input: address = "1.1.1.1"
Output: "1[.]1[.]1[.]1"
    */
    public static String defangIPaddr(String address) {

       // System.out.println(address.replace(".","[.]"));
        StringBuffer sb = new StringBuffer();

        for(int i =0; i<address.length();i++){
            if (address.charAt(i)=='.'){
                sb.append("[.]");
            } else {
                sb.append(address.charAt(i));
            }
        }
        return sb.toString();

    }

/*
Input: operations = ["--X","X++","X++"]
Output: 1
Explanation: The operations are performed as follows:
Initially, X = 0.
--X: X is decremented by 1, X =  0 - 1 = -1.
X++: X is incremented by 1, X = -1 + 1 =  0.
X++: X is incremented by 1, X =  0 + 1 =  1.

*/

    // {"--X", "X++", "X++"}
    public static int finalValueAfterOperations(String[] operations) {
        int x=0;
        for (String in: operations){
            switch (in){
                case "--X": --x;break;
                case "X--": x--;break;
                case "++X": ++x;break;
                case "X++": x++;break;
            }
        }
        return x;
    }

    /*
Input: s = "abcde", t = "edbac"
Output: 12
Explanation: The permutation difference between s and t is equal to |0 - 3| + |1 - 2| + |2 - 4| + |3 - 1| + |4 - 0| = 12
    */
    //s = "abc",  t = "bac"
    public static int findPermutationDifference(String s, String t) {
        int count = 0;
        for(int i =0; i<s.length(); i++) {

            if (t.contains(String.valueOf(s.charAt(i))) && i > t.indexOf(s.charAt(i)))
                count += i - t.indexOf(s.charAt(i));
            else
                count += t.indexOf(s.charAt(i)) - i;
        }
        return count;
    }
/*
You are given a 0-indexed array of strings words and a character x.
Return an array of indices representing the words that contain the character x.
Note that the returned array may be in any order.
Input: words = ["leet","code"], x = "e"
Output: [0,1]
Explanation: "e" occurs in both words: "leet", and "code". Hence, we return indices 0 and 1.
*/

    // ["leet","code"], x = "e"
    public static List<Integer> findWordsContaining(String[] words, char x) {
        ArrayList<Integer> li = new ArrayList<>();
        int temp = 0;
        for (String word: words){
            if(word.contains(String.valueOf(x))){
                li.add(temp);
            }
            temp++;
        }
        return li;
    }


    // ["011001", = 3 i
    //  "000000", = 0
    //  "010100", = 2 i
    //  "001000"] = 1

    // LC 2125
    public static int numberOfBeams(String[] bank) {

        int f =0;
        int[] output = new int[bank.length];
        int index=0;
        for(String s : bank){

            int o =0;
            for(int i=0; i<s.length(); i++){
                if(s.charAt(i) == '1')
                    o++;
            }
            if(o!=0)
                output[index++] = o;
        }
        for (int i=0; i<output.length-1; i++){
           f += output[i]*output[i+1];
        }
        return f;
    }



    // LC 1920
    public static int[] buildArray(int[] nums) {

        int[] out = new int[nums.length];
        for (int i =0; i<nums.length; i++){
            out[i] = nums[nums[i]];
        }
        return out;
    }

/*
Input: nums = [1,2,1]
Output: [1,2,1  ,1,2,1]
Explanation: The array ans is formed as follows:
- ans = [nums[0],nums[1],nums[2],nums[0],nums[1],nums[2]]
- ans = [1,2,1,1,2,1]
*/

    public static int[] getConcatenation(int[] nums) {

        int[] out = new int[nums.length*2];
        int length = nums.length;
        for (int i =0; i<nums.length; i++){
            out[i] = nums[i];
            out[i+length] = nums[i];

        }
        return out;
    }

    //LC 1512
  /*
Input: nums = [1,2,3,1,1,3]
Output: 4
Explanation: There are 4 good pairs (0,3), (0,4), (3,4), (2,5) 0-indexed.
    */
    public static int numIdenticalPairs(int[] nums) {

        int count=0;
        for (int i = 0; i <nums.length-1; i ++){
            for (int j = 0; j <nums.length; j ++){
                if(nums[i]==nums[j] && i<j ){
                    count++;
                }
            }
        }
        return count;
    }

/*
You are given an integer array nums. In one operation, you can add or subtract 1 from any element of nums.
Return the minimum number of operations to make all elements of nums divisible by 3.
Input: nums = [1,2,3,4]
Output: 3
Explanation:
All array elements can be made divisible by 3 using 3 operations:
Subtract 1 from 1.
Add 1 to 2.
Subtract 1 from 4.
*/

    public static int minimumOperations(int[] nums) {
        int count = 0;
        for(int i : nums){
            if(i%3 != 0)
                count++;
        }
        return count;
    }


/*
Write an algorithm to determine if a number n is happy.
A happy number is a number defined by the following process:
Starting with any positive integer, replace the number by the sum of the squares of its digits.
Repeat the process until the number equals 1 (where it will stay), or it loops endlessly in a cycle which does not include 1.
Those numbers for which this process ends in 1 are happy.
Return true if n is a happy number, and false if not.

Input: n = 19
Output: true
Explanation:
12 + 92 = 82
82 + 22 = 68
62 + 82 = 100
12 + 02 + 02 = 1


*/


    // 19
    public static boolean isHappy(int n) {

        int a,b=0;
        while(n != 1){

            a=n/10;
            b=n%10;
           n = a*a + b*b;
        }

        return true;


    }

    /*

Given two strings s and t, determine if they are isomorphic.
Two strings s and t are isomorphic if the characters in s can be replaced to get t.
All occurrences of a character must be replaced with another character while preserving the order of characters. No two characters may map to the same character, but a character may map to itself.

Input: s = "egg", t = "add"
Output: true
Example 2:
*/



    //s="egg" t="add";
    public static boolean isIsomorphic(String s, String t) {

        Map<Character,Character> m = new HashMap<>();
        for(int i =0; i<s.length(); i++){

            if(m.containsKey(s.charAt(i)) && m.get(s.charAt(i)) != t.charAt(i)){
                return false;
            }
            m.put(s.charAt(i),t.charAt(i));
        }
        return true;
    }

/*
Given an integer array nums, return true if any value appears at least twice in the array, and return false if every element is distinct.
Input: nums = [1,2,3,1]
Output: true
*/
// 1 2 3 4 5 5
    public static boolean containsDuplicate(int[] nums) {
        Arrays.sort(nums); // 1 1 2 3 4 5 5 5 7 8
        for (int i = 0; i <nums.length-1; i ++){
            if(nums[i] == nums[i+1])
                return true;
        }
        return false;
    }
}