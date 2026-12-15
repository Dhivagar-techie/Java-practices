public class pract23 {
    static void checkAge(int Age){
            if(Age<18){
                throw new ArithmeticException("Age not meet the Requirement");
            }
            System.out.println("eligible");
        }
    public static void main(String[] args) {
        
        
            try{
                checkAge(3);
            }
            catch(Exception e){
                System.out.println(e.getMessage());
            }
            finally{
                System.out.println("finshed");
            }
        
    }

}
