//vowels or consonents

import java.util.*;

public class Samples6 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the words:");
        String str = sc.nextLine();

        if (str.length() == 1 && Character.isLetter(str.charAt(0))) {
            char ch = Character.toLowerCase(str.charAt(0));

            if (ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u') {
                System.out.println(str + " is a vowel");

            } else {
                System.out.println("it a consonent");
            }

        } else {
            System.out.println("it is inavalid");
        }

    }

}
