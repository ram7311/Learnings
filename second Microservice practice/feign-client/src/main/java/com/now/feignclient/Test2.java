package com.now.feignclient;

public class Test2 {
    public static void main(String[] args) {

        String num1 = "1", num2 = "999";

        StringBuffer sb = new StringBuffer();
        int carry =0;
        for(int i= num1.length()-1, j= num2.length()-1; i>=0 || j>=0 || carry == 1 ; i--, j--){

            int x = i<0 ? 0: num1.charAt(i)-'0';
            int y = j<0 ? 0:  num2.charAt(j)-'0';
            sb.append((x+y+carry)%10);
            carry = (x+y+carry)/10;
        }
        System.out.println(sb.reverse());
    }
}
