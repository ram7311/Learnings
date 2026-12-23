package com.practice.package1;
// source : https://github.com/kunal-kushwaha/DSA-Bootcamp-Java/blob/main/assignments/09-patterns.md

public class Patterns {
    public static void main(String[] args) {
        System.out.println("Good start");
        //pattern1(5);
        //pattern2(5);
        //pattern3(5);
        //pattern4(5);
        //pattern5(5);
        //pattern6(5);
        //pattern7(5);
        //pattern8(500);
        //pattern9(5);
        //pattern10(5);
        //pattern11(5);
        //pattern12(5);
        //pattern13(5);
        //pattern14(5);
        //pattern15(5);
        //findSpecificElementInPT(6,5);
        //findNthRowInPT(6);
        //printNthPT(5000);
        //pattern16GPT(4);
        //pattern16Mine(4);
        //pattern17(5);
        //pattern18(5);
        //pattern19(15);
        //pattern20(5);
        //pattern25(5);
        // pattern35(5);
        pattern17Improved(5);


    }
    /*
    *****
    *****
    *****
    *****
    *****
    */
    static void pattern1(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= n; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
     *
     **
     ***
     ****
     *****
     */
    static void pattern2(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*
     *****
     ****
     ***
     **
     *
     */
    static void pattern3(int n){
        for (int row = 1; row <= n; row++) {
            int numOfItems = (n-row)+1;
            for (int col = 1; col <= numOfItems; col++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    /*

    1
    1 2
    1 2 3
    1 2 3 4
    1 2 3 4 5

     */
    static void pattern4(int n){
        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col+ " ");
            }
            System.out.println();
        }
    }

    /*

     *
     **
     ***
     ****
     *****
     ****
     ***
     **
     *

    */
    static void pattern5(int n){
        for (int row = 1; row <= 2*n; row++) {
            int numOfTimes = row <= n ? row: n-(row-n);
                for (int col = 1; col <= numOfTimes; col++) {
                    System.out.print("*");
                }
            System.out.println();
        }
    }

    /*

    *
   **
  ***
 ****
*****

    */
    static void pattern6(int n){
        for (int row = 1; row <= n; row++) {
            //spaces
            int spaces = n-row;
            for (int col = 1; col <= spaces; col++) {
                System.out.print(" ");
            }
            int stars = n-spaces;
            for (int i = 1; i < stars; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

/*

*****
 ****
  ***
   **
    *

*/
    static void pattern7(int n){
        for (int row = 1; row <= n; row++) {
            //spaces
            int spaces =n-((n-row)+1);
            for (int col = 1; col <= spaces; col++) {
                System.out.print(" ");
            }
            int stars = n-spaces;
            for (int i = 1; i <= stars; i++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

/*

    *
   ***
  *****
 *******
*********

*/
    static void pattern8(int n){
        int counter=0;
        for (int row = 1; row <= n; row++) {
            //spaces
            int spaces = n-row;
            for (int col = 1; col <= spaces; col++) {
                System.out.print(" ");
            }
            int stars = row+counter;
            for (int i = 1; i <= stars; i++) {
                System.out.print("*");
            }
            counter++;
            System.out.println();
        }
    }

/*
*********
 *******
  *****
   ***
    *
*/
    static void pattern9(int n){
        int counter=0 ;
        for (int row = 0; row < n; row++) {
            //spaces
            for (int col = 1; col <= row; col++) {
                System.out.print(" ");
            }
            int stars = 2*n-1-counter;
            for (int i = 1; i <= stars; i++) {
                System.out.print("*");
            }
            counter = counter+2;
            System.out.println();
        }
    }

/*

    *
   * *
  * * *
 * * * *
* * * * *

*/
    static void pattern10(int n){
        int counter=0;
        for (int row = 1; row <= n; row++) {
            //spaces
            int spaces = n-row;
            for (int col = 1; col <= spaces; col++) {
                System.out.print(" ");
            }
            int stars = row+counter;
            for (int i = 1; i <= stars; i++) {
                String print = i%2==0 ? " ": "*";
                System.out.print(print);
            }
            counter++;
            System.out.println();
        }
    }

/*

* * * * *
 * * * *
  * * *
   * *
    *
*/
    static void pattern11(int n){
        int counter = 2*n-1;
        for (int row = 0; row <= n; row++) {
            //spaces
            int spaces =n-(n-row) ;
            for (int col = 1; col <= spaces; col++) {
                System.out.print(" ");
            }
            int stars = counter;
            for (int i = 1; i <= stars; i++) {
                String print = i%2==0 ? " ": "*";
                System.out.print(print);
            }
            counter = counter-2;
            System.out.println();
        }
    }


/*

* * * * *
 * * * *
  * * *
   * *
    *
    *
   * *
  * * *
 * * * *
* * * * *

*/
    static void pattern12(int n){
        int counter1=2*n-1;
        for (int row = 0; row < 2*n; row++) {
            //spaces
            int spaces = row<5 ? n-(n-row): 2*n-row-1 ;
            for (int col = 1; col <= spaces; col++) {
                System.out.print(" ");
            }
            int stars = row<5 ? counter1 : row-spaces ;
            for (int i = 1; i <= stars; i++) {
                String print = i%2==0 ? " ": "*";
                System.out.print(print);
            }
            counter1 = counter1-2;
            System.out.println();
        }
    }

/*

    *
   * *
  *   *
 *     *
*********

*/
    static void pattern13(int n){
        int counter = 1;
        for (int row = 1; row <= n; row++) {
            int spaces = n-row;
            for (int col = 1; col <= spaces; col++) {
                System.out.print(" ");
            }
            for (int i = 1; i <= counter; i++) {
                String print = (i==1 || i==counter || row==n) ? "*": " ";
                System.out.print(print);
            }
            counter = counter+2;
            System.out.println();
        }
    }
/*

*********
 *     *
  *   *
   * *
    *

*/
    static void pattern14(int n){
        int stars = 2*n-1;
        for (int row = 0; row < n; row++) {
            int spaces = n-(n-row);
            for (int col = 1; col <= spaces; col++) {
                System.out.print(" ");
            }
            for (int i = 1; i <= stars; i++) {
                String print = (i==1 || i==stars || row==0) ? "*": " ";
                System.out.print(print);
            }
            stars = stars-2;
            System.out.println();
        }
    }

/*

    *
   * *
  *   *
 *     *
*       *
 *     *
  *   *
   * *
    *

*/
    static void pattern15(int n){
        int stars = -1;
        for (int row = 1; row < 2*n; row++) {
            int spaces = row<n? n-row : row-n;
            for (int col = 1; col <= spaces; col++) {
                System.out.print(" ");
            }
            stars = row<=5? stars+2: stars-2;
            for (int i = 1; i <= stars; i++) {
                String print = (i==1 || i==stars) ? "*": " ";
                System.out.print(print);
            }
            System.out.println();
        }
    }


/*
It's not a pattern It's pascal triangle Hard question
        1
      1   1
    1   2   1
  1   3   3   1
1   4   6   4   1

*/

    // ncr
    static void findSpecificElementInPT(int r, int c){
        int a = 1;
        int b = 1;
        r--;c--;
        for (int i = 0; i < c; i++) {
            a = a*(r-i);
            b=b*(c-i);
        }
        System.out.print(a/b);
    }

    static void findNthRowInPT(int r){
        int ans = 1;
        System.out.print(ans+" ");
        for (int i = 1; i < r; i++) {
            ans = ans*(r-i);
            ans= ans/(i);
            System.out.print(ans+" ");
        }
    }
    static void printNthPT(int r){
        for (int i = 1; i < r; i++) {
            findNthRowInPT(i);
            System.out.println();
        }
    }


    /*
       n = 4
         1
        212
       32123
      4321234
       32123
        212
         1
    */
    static void pattern16GPT(int n) {
        if (n <= 0) return;

        // total rows = upper pyramid + lower pyramid - 1 (shared middle row)
        int totalRows = 2 * n - 1;

        for (int row = 1; row <= totalRows; row++) {
            // 1) Level = width of the current row (1..n..1)
            int level = (row <= n) ? row : (2 * n - row);

            // 2) Leading spaces = n - level
            for (int s = 0; s < n - level; s++) {
                System.out.print(" ");
            }

            // 3) Decreasing numbers: level .. 2 .. 1
            for (int val = level; val >= 1; val--) {
                System.out.print(val);
            }

            // 4) Increasing numbers: 2 .. level
            //    (start from 2 to avoid printing "1" twice in the middle)
            for (int val = 2; val <= level; val++) {
                System.out.print(val);
            }

            System.out.println();
        }
    }




    /*

   1
  212
 32123
4321234
 32123
  212
   1

    */

    static void pattern16Mine(int n){

        for (int row = 1; row < 2*n; row++) {

            int spaces = row<=4 ? n-row:row-n;
            for (int space = 1; space <= spaces; space++) {
                System.out.print(" ");
            }
            int num = n-spaces;
            for (int i = num; i > 1 ; i--) {
                System.out.print(i);
            }
            for (int i = 1; i <=num ; i++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }

    /*

     **********
     ****  ****
     ***    ***
     **      **
     *        *
     *        *
     **      **
     ***    ***
     ****  ****
     **********

     */

    static void pattern17Improved(int n){

        int spaces = -2;
        int stars = 0;
        for (int row = 1; row < 2*n ; row++) {

            spaces = row <=5 ? spaces+2:spaces-2;
            stars = (2*n-spaces)/2;
            for (int preStars = 1; preStars <= stars ; preStars++) {
                System.out.print("*");
            }

            for (int i = 1; i <= spaces; i++) {
                System.out.print(" ");
            }

            for (int preStars = 1; preStars <= stars ; preStars++) {
                System.out.print("*");
            }
            System.out.println();

        }
    }



/*

*        *
**      **
***    ***
****  ****
**********
****  ****
***    ***
**      **
*        *

*/

    static void pattern18(int n){

        for (int row = 1; row <= n; row++) {

            int stars = row;
            int spaces = 2*n - 2*row;
            for (int i = 1; i <= stars ; i++) {
                System.out.print("*");
            }

            for (int i = 1; i <=spaces ; i++) {
                System.out.print(" ");
            }

            for (int i = 1; i <=stars ; i++) {
                System.out.print("*");
            }
            System.out.println();

        }

        for (int row = n-1; row >= 1; row--) {

            int stars = row;
            int spaces = 2*n - 2*row;
            for (int i = 1; i <= stars ; i++) {
                System.out.print("*");
            }

            for (int i = 1; i <=spaces ; i++) {
                System.out.print(" ");
            }

            for (int i = 1; i <=stars ; i++) {
                System.out.print("*");
            }
            System.out.println();

        }
    }

/*

****
*  *
*  *
*  *
****

*/

    static void pattern19(int n){

        int l = (n-1)/2;
        for (int row = 1; row <= n ; row++) {
            int spaces = (row == 1 || row == n) ? 0 : 2*l-2 ;
            int stars = (row == 1 || row == n) ? l : 1;

            for (int i = 1; i <= stars ; i++) {
                System.out.print("*");
            }

            for (int i = 1; i <=spaces ; i++) {
                System.out.print(" ");
            }

            for (int i = 1; i <=stars ; i++) {
                System.out.print("*");
            }
            System.out.println();

        }
    }

    static void pattern19GPT(int n) {
        int width = n; // square shape

        for (int row = 1; row <= n; row++) {

            // First and last row → print all stars
            if (row == 1 || row == n) {
                for (int col = 1; col <= width; col++) {
                    System.out.print("*");
                }
            }
            // Middle rows → star + spaces + star
            else {
                System.out.print("*"); // left border
                for (int col = 1; col <= width - 2; col++) {
                    System.out.print(" ");
                }
                System.out.print("*"); // right border
            }
            System.out.println();
        }
    }


/*

1
0 1
1 0 1
0 1 0 1
1 0 1 0 1

*/

    static void pattern20(int n){

        int num = 0;
        for (int row = 1; row <= n ; row++) {
            num = row%2==0 ? 0 : 1;
            for (int col = 1; col <= row; col++) {
                System.out.print(num+" ");
                num = 1 - num; // toggles between 1 and 0
            }
            System.out.println();
        }
    }


static void pattern25(int n){

    for (int row = 1; row <=n ; row++) {
        for (int space = 1; space <= n-row ; space++) {
            System.out.print(" ");
        }
        if(row==1 || row==n){
            for (int i = 1; i <= n ; i++) {
                System.out.print("*");
            }
        } else {
            System.out.print("*");
            for (int space = 1; space <= n - 2; space++) {
                System.out.print(" ");
            }
            System.out.print("*");
        }
        System.out.println();
    }
}

/*

1      1
12    21
123  321
12344321

*/

    static void pattern35(int n){

        for (int row = 1; row <= n; row++) {
            for (int col = 1; col <= row; col++) {
                System.out.print(col);
            }

            for (int space = 1; space <= 2*n - 2*row ; space++) {
                System.out.print(" ");
            }
            for (int col = row; col >= 1; col--) {
                System.out.print(col);
            }
            System.out.println();
        }
    }
}