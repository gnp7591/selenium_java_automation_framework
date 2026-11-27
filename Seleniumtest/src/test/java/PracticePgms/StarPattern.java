package PracticePgms;

public class StarPattern {
    // pattern start pgm with incremental approach start from 1 star to 5 stars
    static void main(String[] args) {

        for(int i=1;i<=5;i++){

            for(int j=1;j<=i;j++){

                System.out.print("*" +"\t");
            }
            System.out.println(" ");
        }
    }
}
