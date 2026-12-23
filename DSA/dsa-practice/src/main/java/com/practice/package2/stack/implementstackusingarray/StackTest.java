package com.practice.package2.stack.implementstackusingarray;

public class StackTest {
    public static void main(String[] args) {

        MyStack st = new MyStack(5);

        st.push(10);
        st.push(20);
        st.push(30);

        System.out.println(st.pop());  // 30
        System.out.println(st.peek()); // 20
        System.out.println(st.size()); // 2

        st.push(40);
        st.push(50);
        st.push(60);
        st.push(70);   // Overflow if size = 5
    }
}

