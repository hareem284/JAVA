import java.util.*;

public class Main {
    public static boolean palindrom(String w) {
        int first = 0;
        int last = w.length() - 1;
        while (first < last) {
            if (w.charAt(first) == w.charAt(last)) {
                first++;
                last--;

            } else {
                return false;
            }
        }
        return true;

    }

    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        System.out.println("enter a string");
        String w = scn.nextLine();
        // we have to check if the word is a palindrome
        // calling the function
        boolean p = palindrom(w);
        if (p == false) {
            System.out.println("this is not a palindrome");
        }
        if (p) {
            System.out.println("it is a palindrome");
        } else {
            System.out.println("not a palindrome");
        }

    }
}