package PracticePgms;

public class LoopPractice1 {
    //Nested Loops practice example 1

    public static void main(String[] args) {
        int k = 1;

        for (int i = 0; i <= 5; i++) {
            for (int j = 1; j < i; j++) {

                System.out.print(k + "\t");

                k++;
            }
            System.out.println();
        }
    }
}
