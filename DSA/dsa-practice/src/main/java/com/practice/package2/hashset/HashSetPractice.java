package com.practice.package2.hashset;

import java.util.HashSet;
import java.util.Set;

public class HashSetPractice {

    public static void main(String[] args) {

        System.out.println("\n--------------- 1. Contains Duplicate ----------------");
        int[] arr1 = {1, 2, 3, 4, 1};
        System.out.println("Output: " + containsDuplicates(arr1));


        System.out.println("\n--------------- 2. Single Number ----------------");
        int[] arr2 = {4, 1, 2, 1, 2};
        System.out.println("Output: " + singleNumber(arr2));


        System.out.println("\n--------------- 3. Intersection of Two Arrays ----------------");
        int[] a = {4, 9, 5};
        int[] b = {9, 4, 9, 8, 4};
        int[] intersection = intersection(a, b);
        for (int x : intersection) {
            System.out.print(x + " ");
        }


        System.out.println("\n\n--------------- 4. Happy Number ----------------");
        int n = 19;
        System.out.println("Output: " + isHappy(n));


        System.out.println("\n--------------- 5. Missing Number ----------------");
        int[] arr3 = {3, 0, 1};
        System.out.println("Output: " + missingNumber(arr3));


        System.out.println("\n--------------- 6. All Elements Unique ----------------");
        int[] arr4 = {1, 2, 3, 4};
        System.out.println("Output: " + allUnique(arr4));


        System.out.println("\n--------------- 7. First Repeating Element ----------------");
        int[] arr5 = {10, 5, 3, 4, 3, 5, 6};
        System.out.println("Output: " + firstRepeatingElement(arr5));


        System.out.println("\n--------------- 8. Jewels and Stones ----------------");
        String jewels = "aA";
        String stones = "aAAbbbb";
        System.out.println("Output: " + numJewelsInStones(jewels, stones));


        System.out.println("\n--------------- 9. Longest Consecutive Sequence ----------------");
        int[] arr6 = {100, 4, 200, 1, 3, 2};
        System.out.println("Output: " + longestConsecutive(arr6));


        System.out.println("\n--------------- 10. Check if Two Arrays are Disjoint ----------------");
        int[] arr7 = {1, 2, 3};
        int[] arr8 = {4, 5, 6};
        System.out.println("Output: " + areDisjoint(arr7, arr8));
    }


    // -------------------------------------------------
    // 1. Contains Duplicate
    // Input : [1, 2, 3, 4, 1]
    // Output: true
    // Pattern: Duplicate detection using HashSet
    // -------------------------------------------------
    static boolean containsDuplicates(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            if (!set.add(num)) {
                return true;
            }
        }
        return false;
    }


    // -------------------------------------------------
    // 2. Single Number
    // Input : [4, 1, 2, 1, 2]
    // Output: 4
    // Pattern: Add–Remove (cancel duplicates)
    // -------------------------------------------------
    static int singleNumber(int[] arr) {
        HashSet<Integer> set = new HashSet<>();
        for (int num : arr) {
            if (set.contains(num)) {
                set.remove(num);
            } else {
                set.add(num);
            }
        }
        return set.iterator().next();
    }


    // -------------------------------------------------
    // 3. Intersection of Two Arrays
    // Input : [4,9,5], [9,4,9,8,4]
    // Output: [4,9]
    // Pattern: Set intersection
    // -------------------------------------------------
    //        nums1 = {4, 9, 5};
    //        nums2 = {9, 4, 9, 8, 4};
    static int[] intersection(int[] nums1, int[] nums2) {
        Set<Integer> set1 = new HashSet<>();
        Set<Integer> result = new HashSet<>();

        for (int num : nums1) {
            set1.add(num);
        }

        for (int num : nums2) {
            if (set1.contains(num)) {
                result.add(num);
            }
        }

        int[] res = new int[result.size()];
        int i = 0;
        for (int num : result) {
            res[i++] = num;
        }
        return res;
    }


    // -------------------------------------------------
    // 4. Happy Number
    // Input : 19
    // Output: true
    // Pattern: Cycle detection using HashSet
    // -------------------------------------------------
    static boolean isHappy(int n) {
        Set<Integer> seen = new HashSet<>();

        while (n != 1) {
            if (seen.contains(n)) {
                return false;
            }
            seen.add(n);

            int sum = 0;
            while (n > 0) {
                int digit = n % 10;
                sum += digit * digit;
                n /= 10;
            }
            n = sum;
        }
        return true;
    }


    // -------------------------------------------------
    // 5. Missing Number
    // Input : [3,0,1]
    // Output: 2
    // Pattern: Range check using HashSet
    // -------------------------------------------------
    static int missingNumber(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int n = nums.length;
        for (int i = 0; i <= n; i++) {
            if (!set.contains(i)) {
                return i;
            }
        }
        return -1;
    }


    // -------------------------------------------------
    // 6. Check if All Elements are Unique
    // Input : [1,2,3,4]
    // Output: true
    // Pattern: Uniqueness check using HashSet
    // -------------------------------------------------
    static boolean allUnique(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) {
                return false;
            }
        }
        return true;
    }


    // -------------------------------------------------
    // 7. First Repeating Element
    // Input : [10,5,3,4,3,5,6]
    // Output: 3
    // Pattern: First duplicate with early exit
    // -------------------------------------------------
    static int firstRepeatingElement(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            if (!set.add(num)) {
                return num;
            }
        }
        return -1;
    }


    // -------------------------------------------------
    // 8. Jewels and Stones
    // You are given two strings:
    // jewels representing the types of stones that are jewels
    // stones representing the stones you have
    // Each character in stones is a type of stone.
    // Find how many of the stones you have are also jewels.
    // Input : jewels = "aA", stones = "aAAbbbb"
    // Output: 3
    // Pattern: Membership check using HashSet
    // -------------------------------------------------
    static int numJewelsInStones(String jewels, String stones) {
        Set<Character> set = new HashSet<>();
        for (char c : jewels.toCharArray()) {
            set.add(c);
        }

        int count = 0;
        for (char c : stones.toCharArray()) {
            if (set.contains(c)) {
                count++;
            }
        }
        return count;
    }


    // -------------------------------------------------
    // Longest Consecutive Sequence
    // Given an unsorted array of integers nums, find the length of the longest consecutive elements sequence.
    // A consecutive sequence means numbers that follow each other by +1.
    // Order of elements in the array does not matter
    // 9. Longest Consecutive Sequence
    // Input : [100,3,200,1,4,2]
    // Output: 4
    // Pattern: Sequence detection using HashSet
    // -------------------------------------------------
    static int longestConsecutive(int[] nums) {
        Set<Integer> set = new HashSet<>();
        for (int num : nums) {
            set.add(num);
        }

        int longest = 0;

        for (int num : set) {
            if (!set.contains(num - 1)) {
                int current = num;
                int count = 1;

                while (set.contains(current + 1)) {
                    current++;
                    count++;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }


    // -------------------------------------------------
    // 10. Check if Two Arrays are Disjoint
    // Input : [1,2,3], [4,5,6]
    // Output: true
    // Pattern: Disjoint check using HashSet
    // -------------------------------------------------
    static boolean areDisjoint(int[] arr1, int[] arr2) {
        Set<Integer> set = new HashSet<>();
        for (int num : arr1) {
            set.add(num);
        }

        for (int num : arr2) {
            if (set.contains(num)) {
                return false;
            }
        }
        return true;
    }
}
