package com.practice.package2.hashset;

import java.util.*;

public class HashMapEasyPractice {

    public static void main(String[] args) {

        System.out.println("\n1️⃣ Two Sum");
        System.out.println(Arrays.toString(twoSum(new int[]{2,7,11,15}, 9))); // [0, 1]

        System.out.println("\n2️⃣ Contains Duplicate II");
        System.out.println(containsNearbyDuplicate(new int[]{1,2,3,1}, 3)); // true

        System.out.println("\n3️⃣ Valid Anagram");
        System.out.println(isAnagram("anagram", "nagaram")); // true

        System.out.println("\n4️⃣ First Unique Character in a String");
        System.out.println(firstUniqChar("loveleetcode")); // 2

        System.out.println("\n5️⃣ Intersection of Two Arrays II");
        System.out.println(Arrays.toString(intersect(
                new int[]{1,2,2,1},
                new int[]{2,2}
        ))); // [2,2]

        System.out.println("\n6️⃣ Majority Element");
        System.out.println(majorityElement(new int[]{2,2,1,1,1,2,2})); // 2

        System.out.println("\n7️⃣ Two Sum II (Sorted Array)");
        System.out.println(Arrays.toString(twoSumSorted(new int[]{2,7,11,15}, 9))); // [1,2]

        System.out.println("\n8️⃣ Isomorphic Strings");
        System.out.println(isIsomorphic("egg", "add")); // true

        System.out.println("\n9️⃣ Ransom Note");
        System.out.println(canConstruct("aa", "aab")); // true

        System.out.println("\n🔟 Word Pattern");
        System.out.println(wordPattern("abba", "dog cat cat dog")); // true
    }

    /**
     * Question   : Find indices of two numbers whose sum equals the target.
     * Input      : nums = [2,7,11,15], target = 9
     * Output     : [0,1]
     * Explanation: nums[0] + nums[1] = 2 + 7 = 9.
     * Pattern    : HashMap (Seen Before)
     * Approach   : Store value-index, check complement before inserting.
     */
    static int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            int need = target - nums[i];
            if (map.containsKey(need)) {
                return new int[]{map.get(need), i};
            }
            map.put(nums[i], i);
        }
        return new int[]{};
    }

    /**
     * Question   : Check if any duplicate value appears within distance k.
     * Input      : nums = [1,2,3,1], k = 3
     * Output     : true
     * Explanation: Value 1 repeats at indices 0 and 3 (distance ≤ k).
     * Pattern    : HashMap (Last Seen Index)
     * Approach   : Track last index of each value and validate distance.
     */
    static boolean containsNearbyDuplicate(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int i = 0; i < nums.length; i++) {
            if (map.containsKey(nums[i]) && i - map.get(nums[i]) <= k) {
                return true;
            }
            map.put(nums[i], i);
        }
        return false;
    }

    /**
     * Question   : Check whether two strings are anagrams of each other.
     * Input      : s = "anagram", t = "nagaram"
     * Output     : true
     * Explanation: Both strings contain same characters with same frequency.
     * Pattern    : HashMap (Frequency Count)
     * Approach   : Count characters in s and decrement using t.
     */
    static boolean isAnagram(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Integer> map = new HashMap<>();

        for (char c : s.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        for (char c : t.toCharArray()) {
            if (!map.containsKey(c) || map.get(c) == 0) return false;
            map.put(c, map.get(c) - 1);
        }
        return true;
    }

    /**
     * Question   : Find index of first non-repeating character in string.
     * Input      : s = "loveleetcode"
     * Output     : 2
     * Explanation: 'v' is the first character with frequency 1.
     * Pattern    : HashMap + Two Pass
     * Approach   : Count frequency, then scan for count 1.
     */
    static int firstUniqChar(String s) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : s.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        for (int i = 0; i < s.length(); i++)
            if (map.get(s.charAt(i)) == 1) return i;

        return -1;
    }

    /**
     * Question   : Find intersection of two arrays including duplicates.
     * Input      : nums1=[1,2,2,1], nums2=[2,2]
     * Output     : [2,2]
     * Explanation: 2 appears twice in both arrays.
     * Pattern    : HashMap (Frequency)
     * Approach   : Count first array, reduce using second.
     */
    static int[] intersect(int[] nums1, int[] nums2) {
        Map<Integer, Integer> map = new HashMap<>();
        for (int n : nums1)
            map.put(n, map.getOrDefault(n, 0) + 1);

        List<Integer> list = new ArrayList<>();
        for (int n : nums2) {
            if (map.containsKey(n) && map.get(n) > 0) {
                list.add(n);
                map.put(n, map.get(n) - 1);
            }
        }

        int[] res = new int[list.size()];
        for (int i = 0; i < list.size(); i++) res[i] = list.get(i);
        return res;
    }

    /**
     * Question   : Find element appearing more than n/2 times.
     * Input      : nums = [2,2,1,1,1,2,2]
     * Output     : 2
     * Explanation: 2 appears 4 times (> n/2).
     * Pattern    : HashMap (Frequency)
     * Approach   : Count and return once frequency crosses n/2.
     */
    static int majorityElement(int[] nums) {
        Map<Integer, Integer> map = new HashMap<>();
        int n = nums.length;

        for (int num : nums) {
            map.put(num, map.getOrDefault(num, 0) + 1);
            if (map.get(num) > n / 2) return num;
        }
        return -1;
    }

    /**
     * Question   : Find two numbers in sorted array whose sum equals target.
     * Input      : numbers=[2,7,11,15], target=9
     * Output     : [1,2]
     * Explanation: numbers[0] + numbers[1] = 2 + 7.
     * Pattern    : Two Pointers
     * Approach   : Move pointers inward based on sum comparison.
     */
    static int[] twoSumSorted(int[] numbers, int target) {
        int l = 0, r = numbers.length - 1;
        while (l < r) {
            int sum = numbers[l] + numbers[r];
            if (sum == target) return new int[]{l + 1, r + 1};
            if (sum < target) l++;
            else r--;
        }
        return new int[]{};
    }

    /**
     * Question   : Check if two strings are isomorphic.
     * Input      : s="egg", t="add"
     * Output     : true
     * Explanation: Each character maps one-to-one (e→a, g→d).
     * Pattern    : HashMap (Bidirectional Mapping)
     * Approach   : Maintain mapping in both directions.
     */
    static boolean isIsomorphic(String s, String t) {
        if (s.length() != t.length()) return false;
        Map<Character, Character> m1 = new HashMap<>();
        Map<Character, Character> m2 = new HashMap<>();

        for (int i = 0; i < s.length(); i++) {
            char a = s.charAt(i), b = t.charAt(i);
            if (m1.containsKey(a) && m1.get(a) != b) return false;
            if (m2.containsKey(b) && m2.get(b) != a) return false;
            m1.put(a, b);
            m2.put(b, a);
        }
        return true;
    }

    /**
     * Question   : Check if ransomNote can be constructed from magazine.
     * Input      : ransomNote="aa", magazine="aab"
     * Output     : true
     * Explanation: Magazine has enough characters to form ransomNote.
     * Pattern    : HashMap (Frequency)
     * Approach   : Count magazine chars and reduce for ransomNote.
     */
    static boolean canConstruct(String ransomNote, String magazine) {
        Map<Character, Integer> map = new HashMap<>();
        for (char c : magazine.toCharArray())
            map.put(c, map.getOrDefault(c, 0) + 1);

        for (char c : ransomNote.toCharArray()) {
            if (!map.containsKey(c) || map.get(c) == 0) return false;
            map.put(c, map.get(c) - 1);
        }
        return true;
    }

    /**
     * Question   : Verify if string follows given word pattern.
     * Input      : pattern="abba", s="dog cat cat dog"
     * Output     : true
     * Explanation: a→dog, b→cat mapping is consistent.
     * Pattern    : HashMap (Bijective Mapping)
     * Approach   : Map pattern→word and word→pattern.
     */
    static boolean wordPattern(String pattern, String s) {
        String[] words = s.split(" ");
        if (pattern.length() != words.length) return false;

        Map<Character, String> m1 = new HashMap<>();
        Map<String, Character> m2 = new HashMap<>();

        for (int i = 0; i < pattern.length(); i++) {
            char c = pattern.charAt(i);
            String w = words[i];
            if (m1.containsKey(c) && !m1.get(c).equals(w)) return false;
            if (m2.containsKey(w) && m2.get(w) != c) return false;
            m1.put(c, w);
            m2.put(w, c);
        }
        return true;
    }
}