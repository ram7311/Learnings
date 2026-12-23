package my.coding.challenges;

import java.util.Arrays;

public class Testooo {
    public static void main(String[] args) {
        int sum = 0; // 15
        int lahari = 56789; // 15

        while (lahari > 0) {
            sum = sum + lahari % 10;
            lahari = lahari / 10;
            if (lahari == 0 && sum > 9) {
                lahari = sum;
                sum = 0;
            }
        }

        // 6 = 6*5*4*3*2*1
        int finalResult = sum; // 30
        while (sum != 1) {
            finalResult = finalResult * (sum - 1);
            sum--;
        }


        System.out.println("output :" + sum);
        System.out.println("finalResult :" + finalResult);

        interview1();
    }

    // find the most repeated element from the array without using java libraries , use primitives and loops
    public static void interview1() {

        // 1,1,2,3,4,5,5,5,6

        int[] arr = {5, 5, 5, 6, 4, 4, 4, 4, 4, 4};
        int[] out = {0, 0};
        int[] max = {0, 0};

        out[0] = arr[0];
        int idx = 1;
        for (int i = 1; i < arr.length; i++) {
            if (out[0] == arr[i]) {
                out[1] = ++idx;
            } else {
                if (out[1] > max[1]) {
                    max[0] = out[0];
                    max[1] = out[1];
                }
                idx = 1;
                out[0] = arr[i];
                out[1] = idx;
            }
        }

        if(max[1]>out[1])
            System.out.println(max[0]);
        else
            System.out.println(out[0]);
    }
}
