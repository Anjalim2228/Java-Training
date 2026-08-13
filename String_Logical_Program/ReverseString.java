
package String_Logical_Program;

public class ReverseString {
    public static void main(String[] args) {
       
        String name="Anjali";

        char[] arr =name.toCharArray();

        for(int i=arr.length-1; i>=0; i--){            
        System.out.print(arr[i]);
        }

        
    }
}
