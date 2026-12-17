import java.util.*;

public class Samples4 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("enter the 1 st number");
        int num1 = sc.nextInt();
        System.out.println("enter the 2 st number");
        int num2 = sc.nextInt();

        while (num2 >= num1) {
            System.out.println(num1);
            num1++;
        }

    }

}