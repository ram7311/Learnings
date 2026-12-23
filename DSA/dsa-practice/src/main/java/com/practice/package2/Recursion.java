package com.practice.package2;

import java.util.ArrayList;
import java.util.List;

public class Recursion {
    public static void main(String[] args) {

        print(5);
        System.out.println("\n-----------------------------");
        printNTo1(5);
        System.out.println("\n-----------------------------");
        System.out.println(sum(5));
        System.out.println("\n-----------------------------");
        System.out.println(fact(5));
        System.out.println("\n-----------------------------");
        System.out.println(power(2,5));
        int[] arr = {1,2,3,4,5};
        printArray(arr,0);
        System.out.println("\n--------------------------------");
        int[] array = {99,10,2,7};

        System.out.println(maxValue(array,0));
        System.out.println("\n--------------------------------");
        System.out.println(fibo(6));
        System.out.println("\n--------------------------------");
        System.out.println(countDigits(12345));

        System.out.println("\n is palindrome : "+palindrome("madam",0,"madam".length()-1));
        System.out.println("\n--------------------------------");
        int[] arr2 ={2,2,8,8,2} ;//{1,2,3}
        threeDigitEvenNumberBest(arr2);
    }
/*
📌 1. Print numbers from 1 to N
    Example: N = 5 → 1 2 3 4 5
*/
    public static void print(int n){
        if(n==1) {
            System.out.print(n + " ");
            return;
        }
        print(n-1);
        System.out.print(n+" ");
    }
/*
📌 2. Print numbers from N to 1
    Example: N = 5 → 5 4 3 2 1
*/
    public static void printNTo1(int n){
        if(n==1) {
            System.out.print(n + " ");
            return;
        }
        System.out.print(n+" ");
        printNTo1(n-1);
    }
/*
📌 3. Sum of first N numbers
    Example: N = 5 → 1+2+3+4+5 = 15
 */
    public static int sum(int n){
        if(n ==  1){
            return 1;
        }
        return n+sum(n-1);
    }

    /*
📌 4. Factorial of N
    Example: N = 5 → 5*4*3*2*1 = 120
    */
    public static int fact(int n){
        if(n ==  1){
            return 1;
        }
        return n * fact(n - 1);
    }

    /*
    📌 5. Power of a number
        Compute a^b using recursion
        Example: 2^5 = 32
    */
    public static int power(int a, int b) {
        if(b == 1){
            return a;
        }
        return a*power(a,b-1);
    }
/*
    📌 6. Print array values using recursion
    Example: {1,2,3,4} → print each element
*/

    public static void printArray(int[] arr, int index){
        if(index == arr.length-1){
            System.out.print(arr[index]);
            return;
        }
        System.out.print(arr[index]+" ");
        printArray(arr,index+1);
    }

/*
    📌 7. Find maximum value in an array using recursion
    Example: {99,10,2,7} → 10
*/

    public static int maxValue(int[] arr, int index) {
        if (index == arr.length - 1) {
            return arr[index];
        }
        int max = maxValue(arr, index+1);
        max = Math.max(arr[index], max);
        return max;
    }

/*
📌 9. Fibonacci number
Example: fib(6) → 8
*/

    public static int fibo(int n) {

        if(n == 1 || n == 2){
            return 1;
        }
        return fibo(n-1)+fibo(n-2);
    }
/*
📌 10. Count digits of a number
    Example: 12345 → 5
*/
    public static int countDigits(int n){
        if(n == 0){
            return 0;
        }
       return 1+countDigits(n/10);
    }

    /*

📌 8. Check palindrome string using recursion
    Example: "madam" → palindrome
*/

    public static boolean palindrome(String str, int s, int e){
        if(s>e){
            return true;
        }
        if(str.charAt(s) != str.charAt(e)){
            return false;
        }
        return palindrome(str,s+1,e-1);
    }

    // Finding 3-Digit Even Numbers [1, 2, 3]
    // input 1,2,3
    // output 132, 312
    public static void threeDigitEvenNumberBest(int[] arr){

        List<Integer> result = new ArrayList<>();
        int[] freq = new int[10];
        for(int in : arr){
            freq[in]++;
        }

        for (int num = 100; num <= 998; num+=2) {

            int d1 = num/100;
            int d2 = (num/10)%10;
            int d3 = num%10;

            int[] need = new int[10];
            need[d1]++;
            need[d2]++;
            need[d3]++;

            boolean form = true;
            for (int d =0; d<=9; d++){
                if(need[d] > freq[d]){
                    form = false;
                }
            }
            if(form)
                result.add(num);

        }
        System.out.println(result);

    }
}