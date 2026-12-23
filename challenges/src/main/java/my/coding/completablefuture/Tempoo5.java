package my.coding.completablefuture;

import java.util.HashSet;

public class Tempoo5 {

    public static void main(String[] args) {
        lengthOfLongestSubstring();
    }

    /*
Given a string s, find the length of the longest substring without repeating characters.
Input: s = "abcabcbb"
Output: 3
Explanation: The answer is "abc", with the length of 3.

    */

    public static void lengthOfLongestSubstring() {

        String s = "pwwkew";
        int longest=0;
        HashSet<Character> set = new HashSet<>();
        for (Character c: s.toCharArray()){
            if(!set.add(c)){
                longest= Math.max(set.size(), longest);
                set.clear();
                set.add(c);
            }
        }
        System.out.println(longest);
    }
}
