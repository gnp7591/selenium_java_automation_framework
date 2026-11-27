package PracticePgms;

public class LoopDemo3 {
//nested loop number pyramid of 3 using 3 variables with O(n2) complexity

    static void main(String[] args) {

        int k = 3;
        for (int i = 1; i < 5; i++) {
            for (int j = 1; j <=i; j++) {

                System.out.print(k + "\t");

                 k+=3;
            }
            System.out.println();
        }
    }
}
