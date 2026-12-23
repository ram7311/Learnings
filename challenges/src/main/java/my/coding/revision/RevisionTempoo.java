package my.coding.revision;

import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Stack;

public class RevisionTempoo {

    // Read concepts and interview questions regularly and everyday practice code and that should be in efficient everyone should accept that code.

    public static void main(String[] args) {

/*
        int[] in = {3,90,2,7,82};
        // System.out.println(Arrays.toString(twoSumsUsingHashMap(in,9)));
       //System.out.println(isPalindrome(1221));
        soort();

        System.out.println(romanToInt("MCMXCIV"));

        Map<String, String> map = new HashMap<>();
        map.put(")","(");
        map.put("}","{");
        map.put("]","[");

        String s = "";
        System.out.println(isValid(s));*/
       //removeDuplicates();

        //int arr[] = {1, 1, 2, 2, 3, 5, 6, 6, 7};
       // int n = arr.length;

        // removeDuplicates() returns new size of array
        //n = removeDuplicates(arr, n);

        // Print updated array
/*
        for (int i = 0; i < n; i++)
            System.out.print(arr[i] + " ");
*/

        //System.out.println(firstOccuranceOfNeedleIndex("sadbuthellobut","but"));

        int[] arry = {2,4,6,8,10,11};
        System.out.println(searchInsert(arry,7));
    }

    /*
Given an array of integers nums and an integer target, return indices of the two numbers such that they add up to target.
You may assume that each input would have exactly one solution, and you may not use the same element twice.
You can return the answer in any order.

Input: nums = [2,7,11,15], target = 9
Output: [0,1]
Explanation: Because nums[0] + nums[1] == 9, we return [0, 1].
    */
    //Best approach
    public static int[] twoSumsUsingHashMap(int[] nums, int target) {

        Map<Integer, Integer> map = new HashMap<>();
        int[] out2 = new int[2];
        // 2,7,11,15

        for(int i=0; i<nums.length; i++){

            int t = target-nums[i];
            if(map.containsKey(t)){
                out2[0] = map.get(t);
                out2[1] = i;
            }
            map.put(nums[i],i);
        }
        return out2;
    }

    public static boolean isPalindrome(int x) {
        //121
        String s=String.valueOf(x);
        int lastIndex = s.length()-1;
        for(int i=0; i<s.length()/2; i++){
            if(s.charAt(i) != s.charAt(lastIndex-i)){
                return false;
            }
        }
        return true;
    }
/*
Roman numerals are represented by seven different symbols: I, V, X, L, C, D and M.

Symbol       Value
I             1
V             5
X             10
L             50
C             100
D             500
M             1000
Example 1:

Input: s = "III"
Output: 3
Explanation: III = 3.
Example 2:

Input: s = "LVIII"
Output: 58
Explanation: L = 50, V= 5, III = 3.
Example 3:

Input: s = "MCMXCIV"
Output: 1994
Explanation: M = 1000, CM = 900, XC = 90 and IV = 4.

    */
    public static int romanToInt(String s) {


        //MCMXCIV 1000 900
        Map<Character, Integer> map = Map.of(
                'I',1,
                'V',5,
                'X',10,
                'L',50,
                'C',100,
                'D',500,
                'M',1000
        );

        int out=0;
        for(int i=0; i<s.length()-1; i++){

            if(map.get(s.charAt(i)) >= map.get(s.charAt(i+1))){
                out += map.get(s.charAt(i));
            } else{
                out += map.get(s.charAt(i+1))-map.get(s.charAt(i));
                i++;
            }
        }
        if(s.charAt(s.length()-1) <= s.charAt(s.length()-2)){
            out += map.get(s.charAt(s.length()-1));
        }
        return out;
    }

    public static void soort(){

        String[] sa = {"flight", "monkey", "zebra","floor","flunk","flack"};
        System.out.println(longestCommonPrefix(sa));
    }

    //best approach
    public static String longestCommonPrefix(String[] strs) {


        Arrays.sort(strs);
        System.out.println(Arrays.toString(strs));



        return "";
    }


    public static boolean isValid(String s) {
        // (){}[]
        //{[(}]} we can use stack here insert element one by one when open parentheses comes , whenever you receive close parentheses
        //then check the top of the stack(peek you will get recently pushed open parentheses) pop it from stack after all done check
        // stack is empty or not if yes then return true or false

        //( [ } } ] ) ....... ( )

        Stack<Character> stack = new Stack<>();
        for(int i=0; i<s.length(); i++){
            char in=s.charAt(i);
            if(in == '{' || in == '[' || in == '('){
                stack.push(s.charAt(i));
            } else if(stack.peek()=='(' && s.charAt(i)==')'){
                stack.pop();
            } else if(stack.peek()=='{' && s.charAt(i)=='}'){
                stack.pop();
            } else if(stack.peek()=='[' && s.charAt(i)==']'){
                stack.pop();
            } else{
                stack.push(s.charAt(i));
            }
        }
        return stack.isEmpty();
    }

    public static void removeDuplicates() {
        int[] nums = {0,0,1,1,1,2,2,2,3,4,4};
        int idx=0;
        int n= nums.length;
        for (int i =0; i < n-1; i++){
            if(nums[i] != nums[i+1]){
                nums[idx++]=nums[i];
            }
        }
        nums[idx++]=nums[n-1];

        for (int i =idx; i<nums.length; i++){
            nums[i]=0;
        }

        System.out.println(Arrays.toString(nums));
    }



    static int removeDuplicates(int arr[], int n)
    {


        return 0;
    }

    public static int firstOccuranceOfNeedleIndex(String parent, String child){
       // "sadbuthellobut","but"

        int idx=0;
        for(int i=0; i<parent.length();i++){
            if(parent.charAt(i)==child.charAt(idx)){
                idx++;
                if(idx==child.length()-1)
                    return i-(idx-1);
            }
        }
        return -1;
    }

    // nums = [1,3,5,6] target=5 out: 2 (found at 2 index)
    // nums = [1,4,6,8,10,11] target=9 out: 4 (there is no target9, so it can be inserted at 4th index)

     // [1,3,5,6] target = 7
    public static int searchInsert(int[] nums, int target){

        for (int i=0; i< nums.length; i++){
            if(target<=nums[i]){
                return i;
            }
        }
        return nums.length;
    }



}


















