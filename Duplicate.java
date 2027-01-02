//Write a method named removeDuplicates that takes an array 
// of integers as a parameter and returns a new array with duplicates removed.
//  The order of the elements in the new array should be the same as the original array.

import java.util.*;

public class Duplicate {
    // creating a function
    public static void removeduplicate(int[] a, int n) {
        LinkedHashSet<Integer> s = new LinkedHashSet<Integer>();
        for (int i = 0; i < n; i++) {
            s.add(a[i]);
            System.out.println(s);
        }

    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the number of elements");
        int in = scn.nextInt();
        int[] arr = new int[in];
        for (int i = 0; i < in; i++) {
            arr[i] = scn.nextInt();
        }
        removeduplicate(arr, in);
    }
}
