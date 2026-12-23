package my.coding.revision;

import java.util.*;

public class RevisionTempoo3 {

    public static void main(String[] args) {
        //System.out.println(canConstruct("aa","babb"));
       // System.out.println(convertToTitle(4));
        //System.out.println(titleToNumber("ATD"));
        //System.out.println(titleToNumber2("ATD"));

        //mergeTwoSortedArrays();

       // int[] arr = {1,2,1,1,1,2,2};
       // System.out.println(majorityElement(arr));
        //int[] arr = {2,2,5,7,7};
       // System.out.println(singleNumbery(arr));
        //System.out.println("--->"+singleNumbery(arr));
        //int[] ar = {0,1,2,0,7,9};
         //moveZeros(ar);

         //String s ="A man, a plan, a canal: Panama";
         //System.out.println( validPalindrome(s));

        //isPalindrome();
        //int[] a = {9,9,9};
        //System.out.println(Arrays.toString(plusOne()));

        //int[] aa = {1,0,3};
        //System.out.println(missingNumber(aa));

        //int[] aa = {5,4,3,2,6,99,2,2,2,2};
        //System.out.println(thirdMax(aa));

        //int[] a = {4,3,2,7,8,2,3,1};
        //System.out.println(findDisappearedNumbers(a));
        //System.out.println(findDisappearedNumbersBest(a));

       // System.out.println(rotateString("abcde", "cdeab"));
        //System.out.println(rotateStringBest("abcde", "cdeab"));
        int[] aa= {1,1,0,1,1,1};
        System.out.println(findMaxConsecutiveOnes(aa));

    }

    /*

  Given two strings ransomNote and magazine, return true if ransomNote can be constructed by using the letters from magazine and false otherwise.
  Each letter in magazine can only be used once in ransomNote.
  Example 1:
  Input: ransomNote = "aa", magazine = "ab"
  Output: false
  Example 2:
  Input: ransomNote = "aa", magazine = "aab"
  Output: true
      */
//insert magazine chars to hashmap as keys and each count as values, check this ransomenote contains or not.
    public static boolean canConstruct(String ransomNote, String magazine) {

        Map<Character, Integer> map = new HashMap<>();
        for(char c : magazine.toCharArray() ) {
            map.put(c, map.getOrDefault(c,0)+1);
        }
        for (char c: ransomNote.toCharArray()){
            if(!map.containsKey(c)){
                return false;
            }
            if(map.get(c) > 1){
                map.replace(c,map.get(c)-1);
            } else {
                map.remove(c);
            }
        }
        return true;
    }

    /*
Given an integer columnNumber, return its corresponding column title as it appears in an Excel sheet.
Input: columnNumber = 1
Output: "A"
Example 2:
Input: columnNumber = 28
Output: "AB"

}*/


    // A....... Z .. AA  AB  AC  AD
    // 1        26   27  28  29  30%26 reminder is 4 adding 3 to A got D so got last character
    public static String convertToTitle(int columnNumber) {
        StringBuffer sb = new StringBuffer();
        while(columnNumber>0){
            char c = (char)((columnNumber-1) % 26 + 'A');
            sb.append(c);
            columnNumber = (columnNumber-1)/26;
        }
        return sb.reverse().toString();
    }


    // A  T  D .. This way .. XYZ = 24*(26^2) + 25*(26^1) + 26*(26^0)
    // AB 28
    public static int titleToNumber2(String ct) {

        double total=0;

        int j=0;
        for(int i = ct.length()-1; i>=0; i--){
            int val = ct.charAt(i) - 'A';
             total += ++val*Math.pow(26,j++);
        }
        return (int)total;
    }

    public static void mergeTwoSortedArrays() {
        int[] a = {1, 4, 6, 9};
        int[] b = {1, 2, 3, 10, 12};
        int[] out = new int[a.length + b.length];

        int a1=0;
        int b1=0;
        int o1=0;
        while(a.length>a1 && b.length>b1){
            if(a[a1]>b[b1]){
                out[o1++] = b[b1++];
            } else {
                out[o1++] =a[a1++];
            }
        }
        while(a1<a.length){
            out[o1++] = a[a1++];
        }
        while(b1<b.length){
            out[o1++] = b[b1++];
        }
        System.out.println(Arrays.toString(out));
    }

    /*
Given an array nums of size n, return the majority element.
The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
Input: nums = [2,2,1,1,1,2,2]
Output: 2

*/
    // 1,1,1,1,2,2,2,2,2,2
    // 2,2,2,2,2,2,1,1,1,1
    public static int majorityElement(int[] nums) {

        Arrays.sort(nums);
        return nums[nums.length/2];
    }

    /*

Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
You must implement a solution with a linear runtime complexity and use only constant extra space.

Example 1:
Input: nums = [2,2,1]
Output: 1

*/

    // 2,2,5,7,7
    public static int singleNumbery(int[] nums) {
        int n = nums[0];

        for (int i =1; i <nums.length; i++)
            n = n^nums[i];

        return n;
    }

    // 0,1,2,0,7,9
    // 1,0,2,0,7,9
    // 1,2,0,0,7,9
    // 1,2,7,0,0,9
    // 1,2,7,9,0,0
    public static void moveZeros(int[] arr) {
        int snowball =0;
        for(int i=0; i<arr.length; i++){
            if(arr[i]==0 ){
                snowball++;
            } else {
                int temp = arr[i];
                arr[i] = arr[i-snowball];
                arr[i-snowball] = temp;
            }
        }
        System.out.println(Arrays.toString(arr));
    }

    //s = "A man, a plan, a canal: Panama"
    public static boolean validPalindrome(String s) {

        StringBuffer sb = new StringBuffer();
        for(char c : s.toLowerCase().toCharArray()){
            if(Character.isLetter(c))
                sb.append(c);
        }
        StringBuffer sb2 = new StringBuffer(sb);
        return sb2.reverse().compareTo(sb) ==0;
    }

    //Best solution //s = "a,ba" a,B^&m*
    public static boolean isPalindrome() {
        String s = "a,BA";
        int start=0;
        int end=s.length()-1;
        while(start<end){
            if(!Character.isLetter(s.charAt(start))){
                start++;
            } else if(!Character.isLetter(s.charAt(end))){
                end--;
            } else if(Character.toLowerCase(s.charAt(start)) != Character.toLowerCase(s.charAt(end))){
                return false;
            }
        }
        return true;
    }

    //arr = [1,2,3] .... [4 9 9 9]
    public static int[] plusOne() {

        int[] array = {9,9,9,9,9};

        for(int i =array.length-1; i>=0; i--){
            if(array[i] != 9){
                array[i] = array[i]+1;
                return array;
            }
            array[i]=0;
        }
        int[] arr = new int[array.length+1];
        arr[0]=1;
        return arr;
    }

    // nums = [3,0,1] ... [9,6,4,2,3,5,7,0,1]
    //        [0,1,3]
    public static int missingNumber(int[] nums) {


        return 0;
    }

    // Best solution
    public int missingNumberBest(int[] nums) {

        return 0;
    }


    //nums = [2,2,3,1] ... 5, 4, 3 ,6, 2 , 2
    public static int thirdMax(int[] nums) {
        int max = 0;// 5
        int second_max = 0; // 4
        int third_max = 0; // 3
        for (int num :nums){
            if(num>max){
                third_max=second_max;
                second_max=max;
                max=num;
            } else if(num>second_max){
                third_max=second_max;
                second_max=num;
            } else if (num>third_max) {
                third_max=num;
            }
        }
        return third_max;
    }


    // nums = [4,3,2,7,8,2,3,1]  .. 1 2 3 4 7 8
    public static List<Integer> findDisappearedNumbers(int[] nums) {


        List<Integer> out = new ArrayList<>();

        return out;
    }

    //Best Approach

    // nums = [4,3,2,7,8,2,3,1]
    public static List<Integer> findDisappearedNumbersBest(int[] nums) {

        List<Integer> list = new ArrayList<>();
        List<Integer> out = new ArrayList<>();

        return out;
    }
/*
Given two strings s and goal, return true if and only if s can become goal after some number of shifts on s.
A shift on s consists of moving the leftmost character of s to the rightmost position.
For example, if s = "abcde", then it will be "bcdea" after one shift.

    */
    // s = "abcde", goal = "cdeab"
    // abcdeabcde
    public static boolean rotateString(String s, String goal) {

        return false;
    }

    // s = "abcde", goal = "cdeab"
    //Best solution -> when we add s+s then abcdeabcde check goal is substring in this string
    public static boolean rotateStringBest(String s, String goal){

;
        return false;
    }
    /*
Given a binary array nums, return the maximum number of consecutive 1's in the array.
Input: nums = [1,1,0,1,1,1]
Output: 3

*/
    public static int findMaxConsecutiveOnes(int[] nums) {

        int coun=0;
        int max=0;

        for(int i:nums){
            if(i==0){
                coun=0;
            } else{
                coun++;
                if(coun>max)
                    max=coun;
            }
        }
        return max;
    }

    /*

Given a string s, find the first non-repeating character in it and return its index. If it does not exist, return -1.
Input: s = "leetcode"
Output: 0

    */
    public int firstUniqChar(String s) {

        // No unique characters found
        return -1;
    }
}