package com.practice.package2;

import java.util.ArrayDeque;
import java.util.Deque;

public class Testy {
    public static void main(String[] args) {
        Deque<Integer> q = new ArrayDeque<>();
        q.offer(10);
        q.offer(20);
        q.offer(30);

        System.out.println(q.poll()+"----\n");
        for (int x : q) {
            System.out.print(x + " ");
        }

    }
}
