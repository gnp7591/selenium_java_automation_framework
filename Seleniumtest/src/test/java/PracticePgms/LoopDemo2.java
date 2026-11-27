package PracticePgms;

public class LoopDemo2 {
//Nested loops pyramid example 2

    public static void main(String[] args) {


        for (int i = 1; i < 5; i++) {
            for (int j = 1; j <=i; j++) {

                System.out.print(j + "\t");

               // k++;
            }
            System.out.println();
        }
    }
}
