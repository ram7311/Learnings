package my.coding.completablefuture;

import java.util.*;

public class Tempoo3 {

    public static void main(String[] args) {
        //System.out.println(canConstruct("aa","abbb"));
        //System.out.println(convertToTitle(1200));
        //System.out.println(titleToNumber("ATD"));
        //System.out.println(titleToNumber2("ATD"));

        //mergeTwoSortedArrays();

        //int[] arr = {2,2,1,1,1,2,2};
        //System.out.println(majorityElement(arr));
        //int[] arr = {2,2,5,7,7};
        //System.out.println(singleNumber(arr));
        //System.out.println("--->"+singleNumbery(arr));
        //int[] ar = {0,1,2,0,7,9};
        // moveZeros(ar);

        // String s ="A mannoiol, a plan, a canal: Panama";
        //  System.out.println( validPalindrome(s));

        //int[] a = {9,9,9};
        //System.out.println(Arrays.toString(plusOne(a)));

        int[] aa = {1,0,3};
        System.out.println(missingNumber(aa));

        //int[] aa = {5,4,3,2,6,2,2,2,2};
        //System.out.println(thirdMax(aa));

        //int[] a = {4,3,2,7,8,2,3,1};
        //System.out.println(findDisappearedNumbers(a));
        //System.out.println(findDisappearedNumbersBest(a));

       // System.out.println(rotateString("abcde", "cdeab"));
        //System.out.println(rotateStringBest("abcde", "cdeab"));
        //int[] aa= {1,1,0,1,1,1};
        //System.out.println(findMaxConsecutiveOnes(aa));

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

    public static boolean canConstructMyBest(String ransomNote, String magazine) {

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
        while (columnNumber > 0) {
            char ch = (char) ((columnNumber - 1) % 26 + 'A');
            sb.append(ch);
            columnNumber = (columnNumber - 1) / 26;
        }
        return sb.reverse().toString();
    }


    // A  T  D .. This way .. XYZ = 24*(26^2) + 25*(26^1) + 26*(26^0)
    public static int titleToNumber2(String ct) {
        int length = ct.length();
        double total = 0;
        for (int i = 0; i < length; i++) {
            int j = length - 1 - i;
            total += Math.pow(26, j) * (ct.charAt(i) - 'A' + 1); // 65-65+1 = 1
        }
        return (int) total;
    }

    public static void mergeTwoSortedArrays() {

        int[] a = {1, 4, 6, 9};
        int[] b = {1, 2, 3, 10, 12};
        int[] out = new int[a.length + b.length];

        int j = 0;
        int i = 0;
        int idx = 0;
// 1 1 2 3 4 6 9
        while (i < a.length && j < b.length) {

            if (a[i] < b[j]) {
                out[idx++] = a[i++];
            } else {
                out[idx++] = b[j++];
            }
        }
        while (j < b.length) {
            out[idx++] = b[j++];
        }
        while (i < a.length) {
            out[idx++] = a[i++];
        }

        System.out.println(Arrays.toString(out));


    }
/*
Given an array nums of size n, return the majority element.
The majority element is the element that appears more than ⌊n / 2⌋ times. You may assume that the majority element always exists in the array.
Input: nums = [2,2,1,1,1,2,2]
Output: 2

*/
    // 1,1,1,2,2,2,2
    public static int majorityElement(int[] nums) {

        Arrays.sort(nums);
        int n = nums.length;
        int count = 1;
        for (int i = 0; i < n - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                count++;
                if (count > (n / 2)) {
                    return nums[i];
                }
            } else {
                count = 1;
            }
        }
        return 0;
    }

    /*

Given a non-empty array of integers nums, every element appears twice except for one. Find that single one.
You must implement a solution with a linear runtime complexity and use only constant extra space.

Example 1:
Input: nums = [2,2,1]
Output: 1

*/

    // 2 2 3 3 4
    public static int singleNumber(int[] nums) {
        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 1; i++) {
            if (nums[i] == nums[i + 1]) {
                i++;
            } else {
                return nums[i];
            }
        }
        return 0;
    }

    // 2,2,5,7,7
    public static int singleNumbery(int[] nums) {
        int n = nums[0];
        for (int i = 1; i < nums.length; i++) {

            n = n ^ nums[i];
            System.out.println(n);
        }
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

        char[] c = s.toLowerCase().toCharArray();
        StringBuffer sb = new StringBuffer();

        for (int i = c.length - 1; i > 0; i--) {

            if ((int) c[i] >= 97 && ((int) c[i] <= 122)) {
                sb.append(c[i]);
            }
        }
        StringBuffer sbb = new StringBuffer(sb);
        return sbb.reverse().compareTo(sb) == 0;

    }

    //Best solution //s = "a,ba"
    public boolean isPalindrome(String s) {
        if (s.isEmpty()) {
            return true;
        }
        int start = 0;
        int last = s.length() - 1;
        while (start <= last) {
            char currFirst = s.charAt(start);
            char currLast = s.charAt(last);
            if (!Character.isLetterOrDigit(currFirst)) {
                start++;
            } else if (!Character.isLetterOrDigit(currLast)) {
                last--;
            } else {
                if (Character.toLowerCase(currFirst) != Character.toLowerCase(currLast)) {
                    return false;
                }
                start++;
                last--;
            }
        }
        return true;
    }

    //arr = [1,2,3] .... [4 9 9 9]
    public static int[] plusOne(int[] arr) {

        for (int i = arr.length - 1; i >= 0; i--) {

            if (arr[i] != 9) {
                arr[i] = arr[i]++;
                return arr;
            }
            arr[i] = 0;

        }
        arr = new int[arr.length + 1];
        arr[0] = 1;
        return arr;

    }

    // nums = [3,0,1] ... [9,6,4,2,3,5,7,0,1]
    //        [0,1,3]
    public static int missingNumber(int[] nums) {

        Arrays.sort(nums);
        for (int i = 0; i < nums.length - 1; i++) {
            if ((nums[i + 1] - nums[i]) != 1) {
                return ++nums[i];
            }
        }
        return 0;
    }

    // Best solution
    public int missingNumberBest(int[] nums) {
        int n = nums.length;
        int Tsum = (n * (n + 1)) / 2;
        int actualSum = Arrays.stream(nums).sum();
        return Tsum - actualSum;
    }


    //nums = [2,2,3,1] ... 5, 4, 3 ,6, 2 , 2
    public static int thirdMax(int[] nums) {

        int max = 0;// 5
        int second_max = 0; // 4
        int third_max = 0; // 3
        for (int num : nums) {

            if (num > max) {
                third_max = second_max;
                second_max = max;
                max = num;
            } else if (num > second_max) {
                third_max = second_max;
                second_max = num;
            } else if (num > third_max) {
                third_max = num;
            }
        }
        System.out.println(max + "--" + second_max + "--" + third_max);
        return third_max;
    }


    // nums = [4,3,2,7,8,2,3,1]  .. 1 2 3 4 7 8
    public static List<Integer> findDisappearedNumbers(int[] nums) {

        Arrays.sort(nums);
        int element=0;
        int l=0;
        for(int i =0; i< nums.length-1; i++){
            if(nums[i+1]-nums[i]!=1){
                 l= (nums[i+1]-nums[i])-1;
                 element = nums[i];
            }
        }
        List<Integer> out = new ArrayList<>();
        for(int i=0; i<l; i++){
            out.add(++element);
        }
        return out;
    }

    //Best Approach

    // nums = [4,3,2,7,8,2,3,1]
    public static List<Integer> findDisappearedNumbersBest(int[] nums) {

        List<Integer> list = new ArrayList<>();
        List<Integer> out = new ArrayList<>();
        for(int a: nums){
            list.add(a);
        }
        //int ii =list.stream().min(Comparator.comparing(Integer::intValue)).get();
        //int oo=Collections.min(list);
        for(int i=1; i<nums.length; i++){
            if(!list.contains(i)){
                out.add(i);
            }
        }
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
        int first=0;
        int lastIndex=s.length()-1;
        char[] arr = s.toCharArray();
        int i=0;
        while(i<s.length()){
            char c = arr[first];
            for(int k=0; k<arr.length-1; k++){
                arr[k] = arr[k+1];
            }
            arr[lastIndex]=c;
            i++;
            if(goal.equals(String.valueOf(arr))){
                return true;
            }
        }
        return false;
    }

    // s = "abcde", goal = "cdeab"
    //Best solution -> when we add s+s then abcdeabcde check goal is substring in this string
    public static boolean rotateStringBest(String s, String goal){

        s=s.concat(s);
        int idx = s.indexOf(goal.charAt(0));
        String out = s.substring(idx, goal.length()+idx);
        if(out.equalsIgnoreCase(goal)){
            return true;
        }
        System.out.println(out);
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
        for (int num:nums){
            if(num!=1) {
                coun = 0;
            }
            else {
                coun++;
                if(coun>max){
                    max=coun;
                }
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
        // HashMap to store character frequencies
        HashMap<Character, Integer> charCount = new HashMap<>();

        // Count character occurrences
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            charCount.put(c, charCount.getOrDefault(c, 0) + 1);
        }

        // Find the first character with a count of 1
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (charCount.get(c) == 1) {
                return i; // Found the first unique character
            }
        }

        // No unique characters found
        return -1;
    }
}