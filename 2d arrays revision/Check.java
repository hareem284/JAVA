import java.util.*;

public class Check {
    // defining the function
    public static int isNonZeroRow(int r, int[][] a, int c) {
        int nonzero = 0;
        int zero = 0;
        for (int i = 0; i < r; i++) {
            for (int j = 0; j < c; j++) {
                if (a[i][j] == 0) {
                    zero = zero + 1;
                    break;
                }

            }

        }
        return zero;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the number of rows: ");
        int rows = scn.nextInt();
        System.out.println("enter the number of columns: ");
        int col = scn.nextInt();
        // array
        int[][] arr = new int[rows][col];
        System.out.println("enter the values: ");
        for (int i = 0; i < rows; i++) {
            System.out.println("enter the values for row " + i);
            for (int j = 0; j < col; j++) {
                arr[i][j] = scn.nextInt();
            }
        }

        int result = isNonZeroRow(rows, arr, col);

        System.out.println("the number of zero rows are: " + result);
        System.out.println("the number of non zero rows " + (rows - result));
    }
}
