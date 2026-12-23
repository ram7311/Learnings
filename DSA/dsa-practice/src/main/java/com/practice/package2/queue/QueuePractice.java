package com.practice.package2.queue;

import java.util.ArrayDeque;
import java.util.Queue;

public class QueuePractice {
    public static void main(String[] args) {

    }
    public static int firstUniqChar(String s) {

        int[] freq = new int[26];  // frequency of each character
        Queue<int[]> q = new ArrayDeque<>(); // each element = {charIndex, originalIndex}

        for (int i = 0; i < s.length(); i++) {
            int c = s.charAt(i) - 'a';
            freq[c]++;

            // Add current char + its index
            q.offer(new int[]{c, i});

            // Remove all repeating characters from front
            while (!q.isEmpty() && freq[q.peek()[0]] > 1) {
                q.poll();
            }
        }

        // If queue empty → no unique characters
        if (q.isEmpty()) return -1;

        return q.peek()[1]; // return index of first unique char
    }

}
