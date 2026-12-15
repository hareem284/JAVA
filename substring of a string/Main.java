import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        // StringFrequencyI obj = new StringFrequencyI();
        System.out.println("enter a string: ");
        String str1 = scn.nextLine();
        System.out.println("enter the the substring: ");
        String substr = scn.nextLine();
        if (str1.contains(substr)) {
            System.out.println("yes it is a substring of the main string");
        } else {
            System.out.println("is NOT a substring");
        }

    }
}