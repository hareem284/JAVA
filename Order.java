import java.util.*;

public class Order {
    public static boolean checkingsorted(int[] a, int n) {
        for (int i = 1; i < n; i++) {
            if (a[i] < a[i - 1]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the number of elements");
        int in = scn.nextInt();
        int[] arr = new int[in];
        for (int i = 0; i < in; i++) {
            arr[i] = scn.nextInt();
        }

        boolean result = checkingsorted(arr, in);
        if (result == true) {
            System.out.println("this is sorted");
        } else {
            System.out.println("NOT SORTED!");
        }
    }
}
