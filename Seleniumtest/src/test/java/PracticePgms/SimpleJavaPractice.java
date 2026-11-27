package PracticePgms;

public class SimpleJavaPractice {
    public static void main(String[] args){

        //declaring and storing string into a variable

        String str ="QA Automation Engineer";

        //printing length of string

        System.out.println(str.length());

        //converting to uppercase

        System.out.println(str.toUpperCase());

        //checking contents

        if(str.contains("Automation")) {
            System.out.println("keyword found");
        }
        //reversing the string

        String Res="";

        for(int i=str.length()-1;i>=0;i--) {
            Res = Res + str.charAt(i);
        }
        System.out.println("Result reverse string:"+Res);
    }
}
