package PracticePgms;

public class StarPatternRightAngle {

    public static void main(String[] args) {

        for(int i=1;i<=5;i++){

            for(int j=1;j<=5-i;j++){
                //printing spaces
                System.out.print(" " +"\t");
            }
            for(int k=1;k<= 2 * i-1;k++){
                //printing stars
                System.out.print("*" +"\t");
            }
            System.out.println();
        }
    }
}
