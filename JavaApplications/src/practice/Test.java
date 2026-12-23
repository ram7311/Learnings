package practice;

import java.util.Arrays;

public class Test {

    public static void main(String[] args) {

        int[] in = new int[]{2,1,4,8,3,5};

        for (int i = 0; i<in.length;i++){
            for (int j = i+1; j<in.length;j++){
                if(in[i]>in[j]){

                    int temp =in[j];
                    in[j]=in[i];
                    in[i]=temp;
                }
            }
        }
        System.out.println(Arrays.toString(in));

        //Using single for loop

        int[] i = new int[]{2,1,4,8,3,5};
        for (int j=0; j<i.length-1;j++){

            if(i[j]>i[j+1]){
                int t = i[j+1];
                i[j+1] = i[j];
                i[j] = t;
                j=-1;
            }
        }

        System.out.println(Arrays.toString(i));
    }
}
/*
j === 1 2 3
2,1,4,8,3,5
1,2,4,8,3,5
1,2,4,3,8,5


*/
