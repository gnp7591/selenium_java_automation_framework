package PracticePgms;

public class MultiDimensionArray {

    public static void main(String[] args) {

    int[][] a;

        a = new int[][]{{343, 797, 981}, {541, 285, 143}, {294, 753, 120}};

        for(int i=0;i<3;i++){
            for(int j=0;j<3;j++){
                System.out.print(a[i][j]+" ");
            }
            System.out.println();
        }

    }
}
