package String_Logical_Program;

public class reverseThewordOrder {
    public static void main(String[] args) {
        String str="i love java";
        String[] word=str.split(" ");
        
        for( int i=str.length() ; i>=0 ; i--){
            System.out.println(word[i]);
        }
       
    }
}
