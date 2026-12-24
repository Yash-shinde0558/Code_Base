public class palindromeString {
    
    public static void main(String [] args) {

    
        String s = "naman";

        String  rev= "";

        for(int i= s.length() - 1; i>=0 ; i--){

            rev = rev + s.charAt(i);

        }


        if(s.equals(rev)){
            
            System.out.println("Stringh is palindrome...");

        }else{

            System.out.println("String is not palindorme...");

        }












        // String s = "madam";
        // String rev = "";

        // for(int i = s.length() - 1 ; i>=0 ; i--){

        //     rev = rev + s.charAt(i);
        // }

        // if(s.equals(rev)){

        //     System.out.println("String is Palindrome");
        
        // }else{

        //     System.out.println("String is not Palindrome");
        // }
        
    }
}
