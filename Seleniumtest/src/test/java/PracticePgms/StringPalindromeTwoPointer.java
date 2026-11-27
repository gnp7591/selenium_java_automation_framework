package PracticePgms;

import java.util.Scanner;

public class StringPalindromeTwoPointer {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:-");
        String str = sc.nextLine();
        sc.close();
        // two pointer approach for palindrome for complexity reduction
        int left=0;
        int right=str.length()-1;

        while(left<right){

            if(Character.toLowerCase(str.charAt(left))!=Character.toLowerCase(str.charAt(right))){
                System.out.println("not a palindrome");
                return;
            }
            left++;
            right--;
        }
        System.out.println("Palindrome");
    }
}
