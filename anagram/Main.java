import java.util.*;

public class Main {
    public static boolean anagram(char[] str1, char[] str2) {
        // checking the length
        if (str1.length != str2.length) {
            return false;
        }
        // comparing all the characters
        Arrays.sort(str1);
        Arrays.sort(str2);
        for (int i = 0; i < str1.length; i++) {
            if (str1[i] != str2[i]) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter a word: ");
        String input1 = scn.nextLine();
        System.out.println("enter another word: ");
        String input2 = scn.nextLine();
        //
        char[] str1 = input1.toCharArray();
        char[] str2 = input2.toCharArray();
        // calling the function anagram
        boolean result = anagram(str1, str2);
        if (result) {
            System.out.println("is an anagram");
        } else {
            System.out.println("not anagram");
        }
    }
}