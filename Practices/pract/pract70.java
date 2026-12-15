//Remove duplicate characters.
public class pract70 {
    public static void main(String[] args) {

        String str="programming";
         String dupli="";

        for(int i=0;i<str.length();i++){
            char ch=str.charAt(i);

            if(dupli.indexOf(ch)==-1){
                dupli=dupli+i;
            }

}

System.out.println("duplicate  "+dupli);
        
    }
    
}
