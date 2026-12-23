package my.coding;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Optional;
import java.util.OptionalInt;

public class Practice {


    public static void main(String[] args) {

        int[] arr1= {3, 4, 1, 33, 11, 56, 21, 77};

        int max =0; //77
        int second_max =0; //56
        int third_max =0; //33

        for(int i : arr1){
            if(i>max){

               third_max = second_max;
                second_max = max;
               max = i;
            } else if (i>second_max) {
                third_max = second_max;
                second_max = i;
            } else if(i>third_max){
                third_max = i;
            }
        }
        System.out.println(third_max);

        Arrays.stream(arr1).boxed().sorted(Comparator.reverseOrder()).skip(2).findFirst().ifPresent(System.out::print);

        Arrays.stream(arr1).boxed().sorted(Comparator.reverseOrder()).skip(2).findFirst().ifPresent(System.out::print);

    }


}
