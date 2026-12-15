import java.util.*;

public class occurence {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter a string ");
        String str1 = scn.nextLine();
        System.out.println("enter the substring.");
        String substr = scn.nextLine();
        int count = 0;
        int l = str1.length();
        int index = 0;
        while (index != -1) {
            index = str1.indexOf(substr, index);

            if (index != -1) {
                System.out.println("Substring found at index: " + index);
                count++;
                index = index + 1;
            }
        }
        System.out.println(substr + "occurs " + count + "times");

    }
}