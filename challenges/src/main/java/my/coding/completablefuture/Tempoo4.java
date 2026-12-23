package my.coding.completablefuture;

import java.util.*;
import java.util.stream.Collectors;

public class Tempoo4 {
    public static void main(String[] args) {

        //System.out.println(findTheDifference());
        //System.out.println(findTheDifferenceBest());
        //System.out.println(generatePascalTriangle());
        //System.out.println(isSubsequence());
        //System.out.println(longestPalindrome());
        //System.out.println(findContentChildren());
        //System.out.println(Arrays.toString(nextGreaterElement()));
        //System.out.println(fizzBuzz());
        //System.out.println(fizzBuzzBest());
        //System.out.println(Arrays.toString(findWords()));
        //System.out.println(distributeCandies());
        //addTwo();
        //findRelativeRanks();
    }

    public static char findTheDifference() {

       String s = "abcd", t = "abcde";
        List<Character> list = new ArrayList<>();
        for(char c: s.toCharArray())
            list.add(c);
        for (int i = 0; i < t.length(); i++)
            if(!list.contains(t.charAt(i)))
                return t.charAt(i);
        return '-';
    }

    // here we add the corresponding characters ascii numbers of t then remove from sum of s then we will get new one
    public static char findTheDifferenceBest(){
        String s = "", t = "a";
        int sum=0;
        for (int i = 0; i < t.length(); i++)
            sum += t.charAt(i);
        for (int i = 0; i < s.length(); i++)
            sum -= s.charAt(i);
        return (char)sum;
    }

    public static List<List<Integer>> generatePascalTriangle() {

        int rowNum=5;

        List<List<Integer>> outLists = new ArrayList<>();

        List<Integer> firstRow = List.of(1);
        outLists.add(firstRow);

        for(int i = 0; i < rowNum-1; i++){

            List<Integer> currentRow =outLists.get(i);
            List<Integer> nextRow = new ArrayList<>();
            nextRow.add(1);

            for (int j = 1; j<currentRow.size(); j++) {
                nextRow.add(currentRow.get(j)+currentRow.get(j-1));
            }
            nextRow.add(1);
            outLists.add(nextRow);
        }
        return outLists;
    }
/*
Given two strings s and t, return true if s is a subsequence of t, or false otherwise.
A subsequence of a string is a new string that is formed from the original string by deleting some (can be none) of the characters without disturbing the relative positions of the remaining characters. (i.e., "ace" is a subsequence of "abcde" while "aec" is not).
Example 1:
Input: s = "abc", t = "ahbgdc"
Output: true
*/
    public static boolean isSubsequence() {

        String s = "abc", t = "qweryaiiobplc";
        int ti=0;
        int si=0;
        while (ti<t.length()){
            if(s.charAt(si) == t.charAt(ti)) {
                ti++;
                si++;
            } else {
                ti++;
            }
        }
        return s.length() == si;
    }

/*
Input: s = "abccccdd"
Output: 7
Explanation: One longest palindrome that can be built is "dccaccd", whose length is 7.
*/
    public static int longestPalindrome() {

        String s = "cccca";
        int count=0;
        Map<Character, Integer> map = new HashMap<>();
        for (int i = 0; i < s.length(); i++) {
            map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
        }
        System.out.println(map);
        if(map.containsValue(1))
            count++;
        return map.values().stream().mapToInt(i->i).filter(i->i%2==0).sum()+count;
    }
/*
Assume you are an awesome parent and want to give your children some cookies. But, you should give each child at most one cookie.
Each child i has a greed factor g[i], which is the minimum size of a cookie that the child will be content with; and each cookie j has a size s[j]. If s[j] >= g[i], we can assign the cookie j to the child i, and the child i will be content. Your goal is to maximize the number of your content children and output the maximum number.
Example 1:
Input: g = [1,2,3], s = [1,1]
Output: 1
Explanation: You have 3 children and 2 cookies. The greed factors of 3 children are 1, 2, 3.
And even though you have 2 cookies, since their size is both 1, you could only make the child whose greed factor is 1 content.
You need to output 1.

Example 2:
Input: g = [1,2], s = [1,2,3]
Output: 2
Explanation: You have 2 children and 3 cookies. The greed factors of 2 children are 1, 2.
You have 3 cookies and their sizes are big enough to gratify all the children,
You need to output 2.
*/

    public static int findContentChildren() {

        int[] g = {1,2}, s = {1,2,3};
        //int[] g = {1,2,3}, s = {1,1};
        int out=0;
        for (int i = 0; i < s.length; i++) {
            if(s[i]>=g[i])
                out++;
        }
        return out;
    }
/*
The next greater element of some element x in an array is the first greater element that is to the right of x in the same array.
You are given two distinct 0-indexed integer arrays nums1 and nums2, where nums1 is a subset of nums2.
For each 0 <= i < nums1.length, find the index j such that nums1[i] == nums2[j] and determine the next greater element of nums2[j] in nums2. If there is no next greater element, then the answer for this query is -1.
Return an array ans of length nums1.length such that ans[i] is the next greater element as described above.
Example 1:
Input: nums1 = [4,1,2], nums2 = [1,3,4,2]
Output: [-1,3,-1]
Explanation: The next greater element for each value of nums1 is as follows:
- 4 is underlined in nums2 = [1,3,4,2]. There is no next greater element, so the answer is -1.
- 1 is underlined in nums2 = [1,3,4,2]. The next greater element is 3.
- 2 is underlined in nums2 = [1,3,4,2]. There is no next greater element, so the answer is -1.
Example 2:
Input: nums1 = [2,4], nums2 = [1,2,3,4]
Output: [3,-1]
Explanation: The next greater element for each value of nums1 is as follows:
- 2 is underlined in nums2 = [1,2,3,4]. The next greater element is 3.
- 4 is underlined in nums2 = [1,2,3,4]. There is no next greater element, so the answer is -1.
*/

    public static int[] nextGreaterElement() {
        int[] nums1={2,4}, nums2 = {1,2,3,4};
        //int[] nums1={4,1,2}, nums2 = {1,3,4,2};
        int[] out = new int[nums1.length];
        List<Integer> num2List = Arrays.stream(nums2).boxed().toList();
        int length = nums2.length;
        int outIdx=0;
        for(int num:nums1){
            int idx=num2List.indexOf(num);
            if(idx < length-1){
                if(num2List.get(idx)<num2List.get(idx+1)){
                    out[outIdx++]=num2List.get(idx+1);
                } else {
                    out[outIdx++]= -1;
                }
            } else {
                out[outIdx]=-1;
            }
        }
        return out;
    }

/*
Given an integer n, return a string array answer (1-indexed) where:
answer[i] == "FizzBuzz" if i is divisible by 3 and 5.
answer[i] == "Fizz" if i is divisible by 3.
answer[i] == "Buzz" if i is divisible by 5.
answer[i] == i (as a string) if none of the above conditions are true.
Example 1:
Input: n = 3
Output: ["1","2","Fizz"]
Example 2:
Input: n = 5
Output: ["1","2","Fizz","4","Buzz"]
Example 3:
Input: n = 15
Output: ["1","2","Fizz","4","Buzz","Fizz","7","8","Fizz","Buzz","11","Fizz","13","14","FizzBuzz"]
*/
    public static List<String> fizzBuzz() {
        int n=15;
        List<String> list = new ArrayList<>(n);
        for(int i=1; i<=n; i++){
            if(i%3==0 && i%5==0){
                list.add("FizzBuzz");
            } else if(i%3==0){
                list.add("Fizz");
            } else if(i%5==0){
                list.add("Buzz");
            } else {
                list.add(String.valueOf(i));
            }
        }
        return list;
    }

    public static List<String> fizzBuzzBest() {
        int n = 15;
        List<String> list = new ArrayList<>(n);
        for (int i = 1; i <= n; i++) {
            StringBuilder sb = new StringBuilder();
            if (i % 3 == 0) sb.append("Fizz");
            if (i % 5 == 0) sb.append("Buzz");
            list.add(!sb.isEmpty() ? sb.toString() : String.valueOf(i));
        }
        return list;
    }

/*
Given an array of strings words, return the words that can be typed using letters of the alphabet on only one row of American keyboard like the image below.
In the American keyboard:
the first row consists of the characters "qwertyuiop",
the second row consists of the characters "asdfghjkl", and
the third row consists of the characters "zxcvbnm".
Example 1:
Input: words = ["Hello","Alaska","Dad","Peace"]
Output: ["Alaska","Dad"]
*/
    public static String[] findWords() {
        String[] words = {"Hello","Alaska","Dad","Peace"};

        Set<Character> row1 = new HashSet<>();
        Set<Character> row2 = new HashSet<>();
        Set<Character> row3 = new HashSet<>();

        for (char c : "qwertyuiop".toCharArray()) row1.add(c);
        for (char c : "asdfghjkl".toCharArray()) row2.add(c);
        for (char c : "zxcvbnm".toCharArray()) row3.add(c);

        List<String> result = new ArrayList<>();

        for (String word : words) {
            if (canBeTypedOnOneRow(word.toLowerCase(), row1) ||
                    canBeTypedOnOneRow(word.toLowerCase(), row2) ||
                    canBeTypedOnOneRow(word.toLowerCase(), row3)) {
                result.add(word);
            }
        }
        return result.toArray(new String[0]);
    }

    private static boolean canBeTypedOnOneRow(String word, Set<Character> row) {
        for (char c : word.toCharArray()) {
            if (!row.contains(c)) {
                return false;
            }
        }
        return true;
    }

/*
Alice has n candies, where the ith candy is of type candyType[i]. Alice noticed that she started to gain weight, so she visited a doctor.
The doctor advised Alice to only eat n / 2 of the candies she has (n is always even). Alice likes her candies very much, and she wants to eat the maximum number of different types of candies while still following the doctor's advice.
Given the integer array candyType of length n, return the maximum number of different types of candies she can eat if she only eats n / 2 of them.
Example 1:
Input: candyType = [1,1,2,2,3,3]
Output: 3
Explanation: Alice can only eat 6 / 2 = 3 candies. Since there are only 3 types, she can eat one of each type.
Example 2:
Input: candyType = [1,1,2,3]
Output: 2
Explanation: Alice can only eat 4 / 2 = 2 candies. Whether she eats types [1,2], [1,3], or [2,3], she still can only eat 2 different types.
*/

    public static int distributeCandies() {
        int[] candyType = {1,1,2,2};
        Set<Integer> types = new HashSet<>();
        for (int i: candyType) types.add(i);
        return Math.min(types.size(), candyType.length / 2);
    }

    public static void addTwo(){
        String num1 = "1", num2 = "999";

        StringBuffer sb = new StringBuffer();
        int carry =0;
        for(int i= num1.length()-1, j= num2.length()-1; i>=0 || j>=0 || carry == 1 ; i--, j--){

            int x = i<0 ? 0: num1.charAt(i)-'0';
            int y = j<0 ? 0:  num2.charAt(j)-'0';
            sb.append((x+y+carry)%10);
            carry = (x+y+carry)/10;
        }
        System.out.println(sb.reverse());
    }
/*

Input: score = [10,3,8,9,4]
Output: ["Gold Medal","5","Bronze Medal","Silver Medal","4"]
Explanation: The placements are [1st, 5th, 3rd, 2nd, 4th].

*/
    public static void findRelativeRanks() {

        int[] scores = {10,3,8,9,4};// 3 4 8 9 10, 10=1, 9=2, 8=3
        int[] ss = scores.clone();
        String[] result = new String[scores.length];
        Arrays.sort(ss);
        HashMap<Integer, Integer> map = new HashMap<>();
        for (int j=ss.length-1; j >= 0; j-- ){
            map.put(ss[j],ss.length-j);
        }
        int idx=0;
        for (int in : scores){
            switch (map.get(in)){
                case 1 : result[idx++]="Gold Medal";break;
                case 2 : result[idx++]="Silver Medal";break;
                case 3 : result[idx++]="Bronze Medal";break;
                default: result[idx++]=String.valueOf(map.get(in));
            }
        }
        System.out.println(Arrays.toString(result));
    }

    }