package PracticePgms;
import java.util.Scanner;

public class StringPalindrome {

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a String:-");
        String str = sc.nextLine();
        sc.close();
        // palindrome program
        String rev="";


        for(int i=str.length()-1;i>=0;i--){
            rev = rev+str.charAt(i);
        }
        if(str.equalsIgnoreCase(rev)){
            System.out.println("String is palindrome");
        }
        else{
            System.out.println("Not palindrome");
        }
    }
}
