
//Write a method called isNonZeroRow that takes as parameters an integer r and a two-dimensional
//  array array2D of integers. The method should return true if and only if all elements in row r 
// of array2D are not equal to zero.WRITE DOWN THE FUNCTION ONLY.
import java.util.*;

public class NonZero {
    // defining the function
    public static boolean isNonZeroRow(int r, int[][] a, int c) {
        for (int i = 0; i < c; i++) {
            if (a[r][i] == 0) {
                return false;
            }
        }
        return true;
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
        System.out.println("which number of which row index you want to check: ");
        int rowIndex = scn.nextInt();
        boolean result = isNonZeroRow(rowIndex, arr, col);

        if (result) {
            System.out.println("it is a non zero row ");
        } else {
            System.out.println("it has a zero");
        }
    }
}