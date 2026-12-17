import java.util.*;

public class Samples1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("enter the digits");
        int num = sc.nextInt();

        int temp = num;

        int count = 0;

        if (temp == 0) {
            count = 1;

        } else {

            while (temp != 0) {
                count++;
                temp = temp / 10;

            }

            System.out.println("the digits are " + count);

        }

    }
}