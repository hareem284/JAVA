import java.util.*;

public class Main {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the string ");
        String w = scn.nextLine();
        int[] freq = new int[w.length()];
        // coverting the string into a character array
        char[] str1 = w.toCharArray();

        for (int i = 0; i < w.length(); i++) {
            freq[i] = 1;
            //
            for (int j = i + 1; j < w.length(); j++) {
                if (str1[i] == str1[j]) {
                    freq[i]++;
                }
            }

        }
        System.out.println("the frequencies of all the characters are: ");
        for (int i = 0; i < freq.length; i++) {
            System.out.println(str1[i] + " " + freq[i]);

        }

    }
}