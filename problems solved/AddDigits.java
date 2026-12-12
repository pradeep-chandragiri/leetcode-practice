/* 
Given an integer num, 
repeatedly add all its digits until the result has only one digit,
and return it.
 
---------
Input: num = 38
Output: 2
---------

Explanation: The process is

38 --> 3 + 8 --> 11
11 --> 1 + 1 --> 2 

Since 2 has only one digit, return it.
*/

import java.util.Scanner;

public class AddDigits {
    public static int addDigits(int num) {
        int sum = 0;
        int temp = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }

        while (sum > 9) {
            while (sum > 0) {
                temp += sum % 10;
                sum /= 10;
            }
            sum = temp;
            temp = 0;
        }

        return sum;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        // calling addDigits
        int result = addDigits(num);
        System.out.println(result);

        sc.close();
    }
}