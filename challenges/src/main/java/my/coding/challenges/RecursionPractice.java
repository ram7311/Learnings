package my.coding.challenges;
/*This recursion technic is same as like for loop with i-- , recursion means the function calls itself, there should be halting condition
  its like termination condition and actual logic condition, to know how it works look at recursion.png in resources folder*/
public class RecursionPractice {
    static int n1=0;
    static int n2=1;
    static int n3;
    public static void main(String[] args) {
        System.out.println("sum of range of numbers : "+sum(3));
        System.out.println("Print Addition of first 5 numbers : "+ add(1));
        System.out.println("factorial of given number : "+factorial(5));

        System.out.print("Fibonacci series : 0 1");
        fibonacci(10-2);
    }

    //approach-1
    public static int sum(int n){
        if(n==1) { //Halting condition
            return 1;
        }else {
            return n+sum(n-1); //actual logic
        }
    }

    //approach-2
    public static int add(int n){
        if(n==5) { //Halting condition
            return 5;
        }else {
            return n+add(n+1); //actual logic
        }
    }

    public static int factorial(int n){
        if(n==1) { //Halting condition
            return 1;
        }else {
            return n*factorial(n-1); //actual logic
        }
    }

    //sum of two previous number is next number
    public static int fibonacci(int n){

        if(n<=0){
            return 0;
        } else {
            n3=n1+n2;
            System.out.print(" "+n3);
            n1=n2;
            n2=n3;
            return fibonacci(n-1);
        }




    }

}
