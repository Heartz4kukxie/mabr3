import java.util.Scanner;

public class    WeMove {
    public static void main(String[] args) {

//        int[][] matrix = new int[5][5];
//        int[][] matri = {
//                {1, 2, 3},
//                {4, 5, 6},
//                {7, 8, 9},
//                {10, 11, 12}
//        };
//
//        for(int i = 0; i< matri.length; i++) {
//            for (int j = 0; j < matri[i].length; j++) {
//
//                System.out.print(matri[i][j] + " " ) ;
//            }
//            System.out.println();

        Scanner input = new Scanner(System.in);

        System.out.println(" Enter number of rows");
        int rows = input.nextInt();

        System.out.println("Enter number of colums ");
        int colums = input.nextInt();

        int[][] matrix = new int[rows][colums];
        System.out.println("you want " + rows + " rows" + "and" + colums + " colums");

        for (int s = 0; s < rows; s++) {
            for (int p = 0; p < colums; p++) {
                System.out.println("Enter values to fill in matrix");
                System.out.println("Enter [" + s + "]" + "[" + p + "]");
                matrix[s][p] = input.nextInt();
            }
        }
        for (int s = 0; s < rows; s++) {
            for (int p = 0; p < colums; p++) {
                System.out.print(matrix[s][p] + " ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println();
        //code for matrix w random values
//commit

        // Using random values
        int[][] array = new int[3][4];
        for (int k = 0; k < array.length; k++) {
            for (int t = 0; t < array[k].length; t++) {
                array[k][t] = (int) (Math.random() * 10) + 1;

            }
        }
        for (int k = 0; k < array.length; k++) {
            for (int t = 0; t < array[k].length; t++) {
                System.out.print(array[k][t] + " ");

            }
            System.out.println();

        }

    }
}
