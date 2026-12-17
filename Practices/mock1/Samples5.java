import java.util.*;

public class Samples5 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("enter the 1 st number");
        int num = sc.nextInt();

        if (num % 3 == 0 && num % 5 == 0) {
            System.out.println("fizz buzz");
        } else if (num % 5 == 0) {

            System.out.println("buzz");
        } else if (num % 3 == 0) {
            System.out.println("fizz ");
        } else {
            System.out.println("othres");
        }
    }
}