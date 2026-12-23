package com.practice.package2.queue;

import java.util.ArrayDeque;
import java.util.Queue;

/*
Input:
["MovingAverage", "next", "next", "next", "next"]
[[3],               [1],    [10],  [3],    [5]]

Output:
[null, 1.0, 5.5, 4.66667, 6.0]

next(1)   → avg = 1               window = [1]
next(10)  → avg = (1+10)/2 = 5.5  window = [1,10]
next(3)   → avg = (1+10+3)/3      window = [1,10,3]
next(5)   → avg = (10+3+5)/3 = 6  window = [10,3,5]
*/

class MovingAverage {

    private Queue<Integer> q;
    private int size;
    private double sum;

    public MovingAverage(int size) {
        this.size = size;
        this.q = new ArrayDeque<>();
        this.sum = 0.0;
    }

    public double next(int val) {
        // Add new value to window
        q.offer(val);
        sum += val;

        // If window is larger than allowed size → remove oldest
        if (q.size() > size) {
            sum -= q.poll();
        }

        // Return average
        return sum / q.size();
    }
}
