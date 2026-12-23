package com.practice.package2.stack;

import java.util.Arrays;
import java.util.Stack;

public class StackPractice {
    public static void main(String[] args) {
        System.out.println("---------------validParentheses ----------------");
        boolean isValid = validParentheses("({[]})");
        System.out.println("isValid :"+isValid);

        System.out.println("---------------nextGreaterElements ----------------");
        int[] input = {4,5,2,25};
        int[] nextGreaterElements = nextGreaterElements(input);
        System.out.println("nextGreaterElements : "+ Arrays.toString(nextGreaterElements));


        System.out.println("---------------reversePolishNotation ----------------");
        String[] input2 = {"2","1","+","3","*"};
        int result2 = reversePolishNotation(input2);
        System.out.println("reversePolishNotation : "+result2);

        System.out.println("---------------removeAdjacentDuplicates ----------------");
        String input3 = "abbaca";
        String output3 = removeAdjacentDuplicates(input3);
        System.out.println("removeAdjacentDuplicates : "+output3);

        System.out.println("---------------simplifyPath ----------------");
        String s = "/home//foo/";
        String output4 = simplifyPath(s);
        System.out.println("simplifyPath "+output4);

        System.out.println("---------------warmerTemp ----------------");
        int[] input5 = {73,74,75,71,69,72,76,73};
        int[] output5 = warmerTemp(input5);
        System.out.println("warmerTemp : "+Arrays.toString(output5));

        System.out.println("---------------decodeString ----------------");
        String input6 = "3[a2[c]]5[d]"; //3[a2[c]]
        String output6 = decodeString(input6);
        System.out.println("decodeString : "+output6);
    }

    // input = "({[]})", output: true
    static boolean validParentheses(String in) {
        Stack<Character> stack = new Stack<>();

        for (char c : in.toCharArray()) {

            if (c == '(' || c == '[' || c == '{') {
                stack.push(c);
            } else {
                if (stack.isEmpty()) return false;

                if (c == ')' && stack.peek() == '(' || c == ']' && stack.peek() == '[' || c == '}' && stack.peek() == '{') {
                    stack.pop();
                } else {
                    return false;
                }
            }
        }
        return stack.isEmpty();
    }

    // 4,5,2,25
/*
🧩 Problem 2: Next Greater Element
Given an array of integers, for each element find the next greater element on its right side.
If no greater element exists, put -1.
Input:  [4, 5, 2, 25]
Output: [5, 25, 25, -1]
Explanation:
4 → next greater is 5
5 → next greater is 25
2 → next greater is 25
25 → no greater → -1
*/
    static int[] nextGreaterElements(int[] arr) {
        int[] out = new int[arr.length];
        Stack<Integer> stack = new Stack<>();
        for (int i = arr.length-1; i >= 0; i--) {
            while(!stack.isEmpty() && arr[i] > stack.peek()){
                stack.pop();
            }
            if(stack.empty()){
                out[i]=-1;
            } else{
                out[i]=stack.peek();
            }
            stack.push(arr[i]);
        }
        return out;
    }
/*
🧩 Problem 4: Evaluate Reverse Polish Notation
You are given an array of strings tokens representing an arithmetic expression in Reverse Polish Notation (Postfix notation).
Evaluate the expression and return the result as an integer.

Input:  ["2","1","+","3","*"]
Steps:
2 1 +  = 3
3 3 *  = 9
Output: 9
*/
    static int reversePolishNotation(String[] in){
        Stack<Integer> stack = new Stack<>();
        for (String token: in){
            if(token.equals("+") || token.equals("-") || token.equals("*") || token.equals("/")){
                int b = stack.pop();
                int a = stack.pop();
                int c=0;
                switch (token){
                    case "+":c=a+b;break;
                    case "-":c=a-b;break;
                    case "*":c=a*b;break;
                    case "/":c=a/b;break;
                }
                stack.push(c);
            }else {
                stack.push(Integer.parseInt(token));
            }
        }
        return stack.peek();
    }
/*
🧩 Remove All Adjacent Duplicates in String
(Question only — no solution yet)
Given a string s, remove all adjacent duplicate characters repeatedly until no duplicates remain, and return the final string.
Input:  "abbaca"
Output: "ca"

Explanation:
"abbaca" → remove "bb" → "aaca"
"aaca" → remove "aa" → "ca"
*/
    //abbaca
    static String removeAdjacentDuplicates(String in){
        Stack<Character> stack = new Stack<>();
        for (char c : in.toCharArray()){
            if(!stack.isEmpty() && stack.peek() == c){
                stack.pop();
            } else {
                stack.push(c);
            }
        }
        StringBuffer out= new StringBuffer();
        while (!stack.isEmpty()){
            out.append(stack.pop());
        }
        return out.reverse().toString();
    }
/*
🧩 Simplify Path
You are given an absolute path to a file or directory in a Unix-style file system, formatted as a string.
Your task is to simplify the path, resolving:
"." (current directory) → ignore
".." (parent directory) → go back one level
multiple slashes "//" → treat as single slash
Return the canonical path, which must:
start with /
have no trailing slash
no "." or ".." components
have only one slash between directories

Input: "/a/./b/../../c/"
Output: "/c"

*/
    static String simplifyPath(String path) {
        Stack<String> stack = new Stack<>();
        String[] parts = path.split("/");

        for (String part : parts) {
            if (part.equals("") || part.equals(".")) continue;
            else if (part.equals("..")) {
                if (!stack.isEmpty()) stack.pop();
            } else {
                stack.push(part);
            }
        }

        StringBuilder result = new StringBuilder();
        for (String dir : stack) { // we are not popping here. iterating the stack it will iterate from bottom to top
            result.append("/").append(dir);
        }

        return result.isEmpty() ? "/" : result.toString();
    }
/*
    find the next warmer day Daily temperatures
     https://www.youtube.com/watch?v=7MIXlgBfr_U
     Input:  temperatures = [73, 74, 75, 71, 69, 72, 76, 73]
     Output: [1, 1, 4, 2, 1, 1, 0, 0]

    Explanation:
    - For day 0 (73) you wait 1 day to get 74.
    - For day 2 (75) you wait 4 days to get 76.
    - For day 6 (76) no warmer future day → 0.
*/

    // 73,74,75,71,69,72,76,73
    static int[] warmerTemp(int[] input){

        Stack<Integer> stack = new Stack<>();
        int[] res = new int[input.length];

        for (int i = input.length-1; i >= 0  ; i--) {
            while (!stack.isEmpty() && input[i] > input[stack.peek()]){
                stack.pop();
            }
            if(stack.isEmpty()){
                res[i]=0;
            }
            else if(input[i] < input[stack.peek()]){
                res[i] = stack.peek() - i;
            }
            stack.push(i);
        }
        return res;
    }
/*
🧩 Decode String
https://www.youtube.com/watch?v=OywFKNgIHDk
Input:  "3[a]2[bc]"
Output: "aaabcbc"

Explanation:
3[a]  → aaa
2[bc] → bcbc
Final → aaabcbc

Input:  "3[a2[c]]"
Output: "accaccacc"

Reason:
Inside bracket:
    a2[c]   → acc
Outside:
    3[acc]  → accaccacc
*/

    // Input:  "3[a]2[bc]"
    static String decodeString(String input){
        Stack<Integer> numStack = new Stack<>();
        Stack<String> strStack = new Stack<>();
        int num = 0;
        String curr = "";

        for (char c : input.toCharArray()){
            if(Character.isDigit(c)){
                num = num*10 +(c - '0');
            } else if(c == '['){
                numStack.push(num);
                strStack.push(curr);
                System.out.println(" -->"+curr);
                num=0;
                curr="";
            } else if (c ==']'){
                int repeat = numStack.pop();
                StringBuilder sb = new StringBuilder(strStack.pop());
                for (int i = 0; i < repeat; i++) {
                    sb.append(curr);
                }
                curr = sb.toString();
            } else {
                curr += c;
            }
        }
        return curr;
    }

    // https://www.youtube.com/watch?v=7PrncD7v9YQ
    // next greater element II


}