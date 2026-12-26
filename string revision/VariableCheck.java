
//Given a string, determine if the string is a valid Java identifier.
// A Java identifier is a word that is used to name variables, classes, methods, etc.
//Java identifiers must start with a letter or an underscore and can only contain letters,
//numbers, and underscores. Write the function only.
import java.util.*;

public class VariableCheck {
    // defining the function
    public static boolean isvalidIdentifier(String input1) {
        if (input1 == null || input1.isEmpty()) {
            return false;
        }
        char firstChar = input1.charAt(0);
        if (!Character.isLetter(firstChar) && firstChar != '_') {
            return false;
        }
        for (int i = 1; i < input1.length(); i++) {
            char ch = input1.charAt(i);
            if (!Character.isLetterOrDigit(ch) && ch != '_') {
                return false;
            }
        }
        return true;

    }

    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.println("enter your input: ");
        String input1 = scn.nextLine();
        System.out.println("Remember: A valid identifier must:");
        System.out.println("1. Start with a letter or underscore");
        System.out.println("2. Contain only letters, digits, or underscores");
        System.out.println("3. Not be empty");
        boolean result = isvalidIdentifier(input1);
        if (result == false) {
            System.out.println("invalid identifier");

        }
        if (result == true) {
            System.out.println("It is a valid indentifier!");
        }
    }
}