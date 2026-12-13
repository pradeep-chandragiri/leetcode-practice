/*
Given a signed 32-bit integer x, 
return x with its digits reversed. 
If reversing x causes the value to go outside the signed 32-bit integer 
range [-231, 231 - 1], then return 0.

--------
Input: x = 123
Output: 321
--------

Constraints
-231 <= x <= 231 - 1
*/

import java.util.*;

class ReverseNum {
    public static int reverse(int x) {
        int reversed = 0;

        while (x != 0) {
            int newReversed = reversed * 10 + x % 10;
            if ((newReversed - x % 10) / 10 != reversed) {
                return 0;
            }
            reversed = newReversed;
            x /= 10;
        }

        return reversed;
    }

    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);
        int x = sc.nextInt();
        System.out.println(reverse(x));
        sc.close();
    }
}