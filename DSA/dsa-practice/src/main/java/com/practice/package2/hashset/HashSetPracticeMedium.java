package com.practice.package2.hashset;

import java.util.*;

public class HashSetPracticeMedium {
    public static void main(String[] args) {

        System.out.println("\n--------------- 1. longestSubstringLength ----------------");
        String input1 = "pwwkew";// bbbbbbbb , abcabcbb , pwwkew
        System.out.println("Output: " + longestSubstringLength(input1));

        System.out.println("\n2️⃣ Longest Repeating Character Replacement");
        System.out.println(characterReplacement("AABABBA", 1)); // 4

        System.out.println("\n3️⃣ Find All Duplicates in an Array");
        int[] dupArr = {4,3,2,7,8,2,3,1};
        System.out.println(findDuplicates(dupArr)); // [2, 3]

        System.out.println("\n--------------- 1. elementsAppearTwice ----------------");
        int[] input2 = {2,2,2,3,3,4};
        System.out.println("Output: "+elementsAppearTwice(input2));

        System.out.println("\n--------------- 1. shortestUnsortedSubArrayLength ----------------");
        int[] input3 = {1,14,10,8,30,2,50,20,100,500};
        System.out.println("Output: " + shortestUnsortedSubArrayLength(input3));

        System.out.println("\n--------------- 1. longestConsequentSequence ----------------");
        int[] input4 = {1,1,2,3,4,5,2,50,20,45,46,47,48,49,50};
        System.out.println("Output: " + longestConsequentSequence(input4));


        System.out.println("\n--------------- 1. longestConsequentSequenceNotSideBySide ----------------");
        int[] input5 = {2,1,3,5,4,20,50};
        System.out.println("Output5: " + longestConsequentSequenceNotSideBySide(input5));

        System.out.println("\n4️⃣ Subarray Sum Equals K");
        int[] sumArr = {1,2,1,2};
        System.out.println(subarraySumEqualsK(sumArr, 3)); // 2
    }
    // pwwkew
// Longest Substring Without Repeating Characters
    static int longestSubstringLength(String input) {
        Set<Character> set = new HashSet<>();

        int left = 0;
        int maxLength = 0;

        for (int right = 0; right < input.length(); right++) {
            char c = input.charAt(right);

            // FIX: remove until duplicate is gone
            while (set.contains(c)) {
                set.remove(input.charAt(left));
                left++;
            }

            set.add(c);
            maxLength = Math.max(maxLength, set.size());
        }

        return maxLength;
    }



    /**
     * Input  : s = "AABABBA", k = 1
     * Output : 4
     * Pattern: Sliding Window + Frequency Array
     * Approach: Maintain max frequency in window and shrink when replacements exceed k.
     */
    static int characterReplacement(String s, int k) {
        int[] freq = new int[26];
        int left = 0, maxFreq = 0, maxLen = 0;

        for (int right = 0; right < s.length(); right++) {
            freq[s.charAt(right) - 'A']++;
            maxFreq = Math.max(maxFreq, freq[s.charAt(right) - 'A']);

            while ((right - left + 1) - maxFreq > k) {
                freq[s.charAt(left) - 'A']--;
                left++;
            }
            maxLen = Math.max(maxLen, right - left + 1);
        }
        return maxLen;
    }


    /**
     * Input  : [4,3,2,7,8,2,3,1]
     * Output : [2,3]
     * Pattern: HashSet / Frequency
     * Approach: Track seen numbers; if already seen, add to result.
     */
    static List<Integer> findDuplicates(int[] nums) {
        List<Integer> result = new ArrayList<>();
        Set<Integer> set = new HashSet<>();

        for (int num : nums) {
            if (!set.add(num)) {
                result.add(num);
            }
        }
        return result;
    }

    /**
     * Question      : Find elements that appear exactly twice in the array.
     * Input         : [2,2,2,3,3,4]
     * Output        : [3]
     * Explanation   : 2 appears three times so removed; 3 appears exactly twice.
     * Pattern       : Frequency Array
     * Approach      : Track frequency and add on second occurrence, remove if more.
     */

    static List<Integer> elementsAppearTwice(int[] input){
        List<Integer> list = new ArrayList<>();
        int[] freq = new int[10];
        for (int i : input){
            freq[i]++;
            if(freq[i] == 2){
                list.add(i);
            }
            else if(freq[i] > 2) {
                list.remove(Integer.valueOf(i)); // list.remove(i) --> i is primitive so it call remove(index). another overloaded method remove(object) that will remove element
            }
        }
        return list;
    }

    // https://www.youtube.com/watch?v=hZmwvBIJXPg&list=PLLT4EuYB4kIb0G4k2LxdIs2dCaj9vebqC&index=8
    // 1 14 10 8 30 2 50 20 100 500, if we sort a specific array length of elements then entire array will become sorted here
    // 14 to 50 elements sorted then entire array will be in ascending order we have to return 14 to 50 length.
    // approach : find min,max like a element position correct or not 1-14-10 actually middle element must be like prev<middle<next if not
    // then find max,min in them, here min 2 max 50 so find where this belongs to 2 at index 1, 50 at index 8 finally 8-1+1 done

    static int shortestUnsortedSubArrayLength(int[] input){

        int min=Integer.MAX_VALUE, max=Integer.MIN_VALUE;
        for (int i = 0; i < input.length; i++) {
            if(i==0 &&  input[i] > input[i+1]){
                min = Math.min(min,input[i]);
                max = Math.max(max,input[i]);
            } else if (i==input.length-1 && input[i] < input[i-1]) {
                min = Math.min(min,input[i]);
                max = Math.max(max,input[i]);
            }
            else if((i!=0 && i!=input.length-1) && (input[i] > input[i+1] || input[i] < input[i-1])){
                min = Math.min(min,input[i]);
                max = Math.max(max,input[i]);
            }
        }
        int i,j;
        for (i = 0; i < input.length && input[i] < min; i++);
        for (j = input.length-1; j >=0 && input[j] > max; j--);

        return j-i+1;
    }

    /**
     * Question      : Find the length of the longest consecutive increasing sequence (adjacent elements).
     * Input         : [1,1,2,3,4,5,2,50,20]
     * Output        : 5
     * Explanation   : Sequence 1,2,3,4,5 is the longest consecutive adjacent sequence.
     * Pattern       : Array Traversal
     * Approach      : Traverse array and count consecutive adjacent increments.
     */

    static int longestConsequentSequence(int[] input){

        int count=0,maxCount=0;
        for (int i = 0; i < input.length-1; i++) {
            if(input[i]+1 == input[i+1]){
                count++;
                maxCount=Math.max(maxCount,count);
            }else{
                count=0;
            }
        }
        return maxCount+1;
        }

    /**
     * Question      : Find the length of the longest consecutive sequence in an unsorted array.
     * Input         : [2,1,3,5,4,20,50]
     * Output        : 5
     * Explanation   : Longest sequence is 1,2,3,4,5.
     * Pattern       : HashSet
     * Approach      : Start counting only from numbers without a predecessor.  approach store in set, check element-1 exists then ignore if not exists check element+1 exists then increment the counter
     */

    static int longestConsequentSequenceNotSideBySide(int[] input){

        int count=0, max=0;
        Set<Integer> set = new HashSet<>();
        for (int i:input){
            set.add(i);
        }
        for(int i: input){
            if(!set.contains(i-1)){ // 1-1 = 0
                while(set.contains(i+1)){// 2 3 4 5
                    count++;
                    i++;
                    max = Math.max(max,count);
                }
                count=0;
            }
        }
        return max+1;
    }




    // 1 2 1 3 4
    static int countNumberOfSubarrays(int[] nums) { // or n*(n+1)/2

        int count = 0, left =0;
        for (int right = 0; right < nums.length; right++) {
            count += right-left+1;
        }
        return count;
    }

    // 1 2 1 3 4 , k = 3, above,this question is to understand next problems
    static int countNumberOfSubarraysKLength(int[] nums,int k) {

        int count = 0, left =0;
        for (int right = 0; right < nums.length; right++) {
            if(right-left+1 == k){
                count++;
                left++;

            }
        }
        return count;
    }
    // input : 1,2,3,4
    //outptut: 9
    static int countSubarraysAtMost3(int[] nums) {
        int left = 0, count = 0;

        for (int right = 0; right < nums.length; right++) {

            // shrink if window size > 3
            if (right - left + 1 > 3) {
                left++;
            }

            // all subarrays ending at 'right'
            count += (right - left + 1);
        }

        return count;
    }

    /** <a href="https://www.youtube.com/watch?v=akwRFY2eyXs&t=804s">...</a>
     * Question      : Count sub arrays with at most K distinct elements.
     * Input         : nums = [1,2,1,3,4], k = 3
     * Output        : 13
     * Explanation   : All sub arrays having distinct elements ≤ 3 are counted.
     * Pattern       : Sliding Window + HashMap
     * Approach      : Expand window, shrink when distinct count exceeds k, add window size.
     */

    static int subarraysAtMostKDistinct(int[] nums, int k) {
        int left = 0, count = 0;
        Map<Integer, Integer> freq = new HashMap<>();

        for (int right = 0; right < nums.length; right++) {
            freq.put(nums[right], freq.getOrDefault(nums[right], 0) + 1);

            //// shrink if distinct > 3
            while (freq.size() > k) {
                freq.put(nums[left], freq.get(nums[left]) - 1);
                if (freq.get(nums[left]) == 0) {
                    freq.remove(nums[left]);
                }
                left++;
            }

            count += (right - left + 1);
        }
        return count;
    }



    // why 3-2 means in atmost 3 output is 13(has 1,2,3 distinct integers sub arrays), 2 output is 10 (has 1,2 distinct integers sub arrays)
    // when subtract them 3-2 will get only 3 distinct integers sub arrays.
    static int subarraysExactly3Distinct(int[] nums) {
        return subarraysAtMostKDistinct(nums, 3)
                - subarraysAtMostKDistinct(nums, 2);
    }

    /**
     * Question      : Find the sum of elements between indices L and R (inclusive).
     * Input         : nums = [1,2,3,4], L = 1, R = 3
     * Output        : 9
     * Explanation   : Sum from index 1 to 3 → 2 + 3 + 4 = 9.
     * Pattern       : Prefix Sum + HashMap
     * Approach      : Store prefix sums and subtract to get range sum in O(1).
     */

    static int rangeSum(int[] nums, int L, int R) {
        Map<Integer, Integer> map = new HashMap<>();

        int sum = 0;
        for (int i = 0; i < nums.length; i++) {
            sum += nums[i];
            map.put(i, sum);
        }

        if (L == 0) {
            return map.get(R);
        }
        return map.get(R) - map.get(L - 1);
    }

    /**
     * Input  : nums = [1,1,1], k = 2
     * Output : 2
     * Pattern: Prefix Sum + HashMap
     * Approach: Store prefix sum frequencies and count sub arrays with sum = k.
     */
    // 1,2,1,2 k = 3
    static int subarraySumEqualsK(int[] nums, int k) {
        Map<Integer, Integer> map = new HashMap<>();
        map.put(0, 1);

        int prefixSum = 0, count = 0;

        for (int num : nums) {
            prefixSum += num;

            if (map.containsKey(prefixSum - k)) {
                count += map.get(prefixSum - k);
            }

            map.put(prefixSum, map.getOrDefault(prefixSum, 0) + 1);
        }
        return count;
    }

}