public class pract21 {
    public static void main(String[] args) {
        int[] arr = { 1, 12, 3, 2, 45, 6, 7 };

        try {
            System.out.println(arr[8]);
        } catch (Exception e) {
            System.out.println(e.getMessage());
        }

        System.out.println("program finished");
    }
}
