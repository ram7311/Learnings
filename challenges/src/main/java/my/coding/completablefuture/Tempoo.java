package my.coding.completablefuture;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class Tempoo {

    //read concepts and interview questions regularly and everyday practice code and that should be efficient everyone should accept that code.

    public static void main(String[] args) {


        int[] in = {3,3};
        // System.out.println(Arrays.toString(twoSumsUsingHashMap(in,6)));
       // System.out.println(isPalindrome2(1221));
        soort();

        Map<String, String> map = new HashMap<>();
        map.put("(",")");
        map.put("{","}");
        map.put("[","]");

        String s = "([}}])";
        //System.out.println(isValid(s));
       //removeDuplicates();

        int arr[] = {1, 1, 2, 2, 3, 5, 6, 6, 7};
        int n = arr.length;

        // removeDuplicates() returns new size of array
        //n = removeDuplicates(arr, n);

        // Print updated array
/*
        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");
*/

        System.out.println(firstOccuranceOfNeedleIndex("sadbuthellobut","but"));

        int[] arry = {1,4,6,8,10,11};
        System.out.println(searchInsert(arry,12));

        System.out.println( isPalindrome4(1221) );
    }
    // 1. two sum
    public static int[] twoSum(int[] nums, int target) {

        int[] out = new int[2];
        // 3, 2, 4
        for(int i=0; i<nums.length;i++){
            for(int j=0;j<nums.length;j++){
                if(i!=j && (nums[i]+nums[j])==target){
                    out[0]=i;
                    out[1]=j;
                    return out;
                }
            }
        }
        return out;
    }
/*
Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
*/
    //Best approach
    public static int[] twoSumsUsingHashMap(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();
        int[] out2 = new int[2];
        // 2,7,11,15
        for (int i = 0; i < nums.length; i++) {
            int complement = target - nums[i];
            if (map.containsKey(complement)) {
                out2[0] = map.get(complement);
                out2[1] = i;
                return out2;
            }
            map.put(nums[i], i);
        }
        return out2;
    }

    public boolean isPalindrome(int x) {

        //121
        StringBuffer sb = new StringBuffer();
        String temp = String.valueOf(x);
        while(x>0){
            int last = x%10;
            sb.append(String.valueOf(last));
            x = x/10;
        }

        return temp.contentEquals(sb);
    }

    public static boolean isPalindrome2(int x) {

        //1 2 2 1
        String in = String.valueOf(x);
        int counter = 0;
        int n = in.length()/2;
        for(int i=0; i<n;i++){
            if(in.charAt(i) == in.charAt(in.length()-1-i)){
                counter++;
            }
        }
        return n==counter;
    }

    //Best approach
    // 1 2 2 1
    public boolean isPalindrome3(int x) {
        String s = String.valueOf(x);
        int n = s.length();
        for (int i=0; i<n/2; i++) {
            if (s.charAt(i) != s.charAt(n-i-1)) return false;
        }
        return true;
    }

    //Best approach without conversion
    // 1 2 2 1
    public static boolean isPalindrome4(int x) {
        int input = x;
        int last = 0;
        int output = 0;

        while(x>0) {
            last = x % 10; // 1
            output = (output*10)+last;
            x = x/10; // 1 2 2
        }
        System.out.println(" ispalindrome4 --> " + output);
        return input == output;
    }

    //my
    public int romanToInt(String s) {

        Map<Character, Integer> map = new HashMap<>();
        map.put('I',1);
        map.put('V',5);
        map.put('X',10);
        map.put('L',50);
        map.put('C',100);
        map.put('D',500);
        map.put('M',1000);
        // I V X
        char[] in =s.toCharArray();
        int output=0;

        for(int i=0; i<in.length; i++){

            if(i!=(in.length-1) && map.get(in[i])<map.get(in[i+1])){
                output += map.get(in[i+1])-map.get(in[i]);
                i++;
            }
            else{
                output += map.get(in[i]);
            }
        }
        return output;
    }

    public static void soort(){

        String[] sa = {"flight", "floor","flunk","flack"};
        System.out.println(longestCommonPrefix(sa));
    }

    //best approach
    public static String longestCommonPrefix(String[] strs) {
        Arrays.sort(strs);
        System.out.println(Arrays.toString(strs));
        String s1 = strs[0];
        String s2 = strs[strs.length-1];
        int idx = 0;
        while(idx < s1.length() && idx < s2.length()){
            if(s1.charAt(idx) == s2.charAt(idx)){
                idx++;
            } else {
                break;
            }
        }
        return s1.substring(0, idx);
    }


    public static boolean isValid(String s) {
        // (){}[]
        //{[()]} we can use stack here insert element one by one when open parentheses comes , whenever you receive close parentheses
        //then check the top of the stack(peek you will get recently pushed open parentheses) pop it from stack after all done check
        // stack is empty or not if yes then return true or false

        //( [ } } ] ) ....... ( )
        Stack<Character> stack = new Stack<>();
        for(Character c : s.toCharArray()){
            //{ [ ( ) ] }
            if ( c == ')' && !stack.isEmpty() &&  stack.peek() == '('){
                stack.pop();
            } else if ( c == ']' && !stack.isEmpty() &&  stack.peek() == '['){
                stack.pop();
            } else if ( c == '}' && !stack.isEmpty() &&  stack.peek() == '{'){
                stack.pop();
            }
            stack.push(c);

        }
        System.out.println(stack);

        return stack.isEmpty();
    }

    public static void removeDuplicates() {
        // nums = [1,1,2]
        int dd = 0;
        int[] nums = {1, 1, 2, 2, 3, 5, 6, 6, 7};
        int[] out = new int[nums.length];

        for (int i = 0; i < nums.length - 1; i++) {
            if(nums[i] != nums[i+1]){
                out[dd++] = nums[i];
            }

        }
        out[dd]=nums[nums.length-1];
        System.out.println(Arrays.toString(out));
        for (int j=0;j<dd+1;j++){
            nums[j]=out[j];
             }
        System.out.println(Arrays.toString(nums));
        System.out.println(out.length);

    }


    // 1 1 2 3 4 4
    static int removeDuplicates(int arr[], int n)
    {
        int[] temp = new int[n];

        int j = 0;
        for (int i = 0; i < n - 1; i++)

            if (arr[i] != arr[i + 1])
                temp[j++] = arr[i];

        temp[j++] = arr[n - 1];

        for (int i = 0; i < j; i++)
            arr[i] = temp[i];

        return j;
    }

    public static int firstOccuranceOfNeedleIndex(String parent, String child){

        //parent = sadbuthellobut
        //child = but
        for (int i =0; i<parent.length(); i++){

            if(parent.charAt(i) == child.charAt(0)){

                if(parent.substring(i, i+child.length()).equals(child)){
                    return i;
                }
            }
        }
        return -1;
    }

    // nums = [1,3,5,6] target=5 out: 2 (found at 2 index)
    // nums = [1,4,6,8,10,11] target=9 out: 4 (there is no target9, so it can be inserted at 4th index)

     // [1,3,5,6] target = 7
    public static int searchInsert(int[] nums, int target){

        for (int i=0; i < nums.length; i++){
            if(i==nums.length-1){
                return i+1;
            }
            else if(target==nums[i] || target<nums[i]){
                return i;
            }
        }
        return 404;
    }

}