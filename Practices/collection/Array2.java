import java.util.*;

public class Array2 {
    public static void main(String[] args) {

        ArrayList<Integer> num = new ArrayList<>();
     int sum=0;

        num.add(45);
        num.add(12);
        num.add(67);
        num.add(8);
        num.add(34);

     for (int i=0;i<num.size()-1;i++){
        sum=sum+num.get(i);

     }

    System.out.println(sum);
    }
}