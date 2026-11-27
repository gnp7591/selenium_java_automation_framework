package PracticePgms.InterviewPgms;

import java.util.Scanner;

public class CountVowelsAndConsonants {
    // WAP to count Vowels and consonants from a string and print it

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter String:-");
        String str = sc.nextLine();
        sc.close();

        int vowels = 0;
        int consonents = 0;

        str = str.toLowerCase();

        for (int i = 0; i < str.length(); i++) {
            char ch = str.charAt(i);
            if (Character.isLetter(ch)) {
                if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                    vowels++;
                } else {
                    consonents++;
                }

            }
        }
        System.out.println("Vowels in String:" + vowels);
        System.out.println("Consonants in String:" + consonents);
    }
}
