import java.util.*;

class Main {
    public static void main(String[] args) {

        String firstname = "hareem";
        String lastname = "irfan";
        System.out.println(firstname + " " + lastname);
        Scanner scn = new Scanner(System.in);
        System.out.println("enter the number of charcters in the string: ");
        int n = scn.nextInt();
        System.out.println("enter a string: ");
        scn.nextLine();
        String word = scn.nextLine();
        System.out.println("enter ");
        String firstword = scn.next();
        System.out.println(n);
        System.out.println(word);
        System.out.println(firstword);
        StringBuilder sb = new StringBuilder(word);
        System.out.println("reversing the string!!" + sb.reverse());

    }
}