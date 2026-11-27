package PracticePgms;

public class StarPatternInverted {

        // pattern start pgm with incremental reverse approach start from 5 stars to 1 stars
    public static void main(String[] args) {

            for(int i=1;i<=5;i++){

                for(int j=1;j<=5-i+1;j++){

                    System.out.print("*" +"\t");
                }
                System.out.println();
            }
        }
    }

