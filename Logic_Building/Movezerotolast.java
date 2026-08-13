package Logic_Building ;
import java.util.*;
public class Movezerotolast {
    public static void main(String[] args) {

        int arr[]={2,3,0,6,0,1,0,7} , temp , j=0;

        for(int i = 0 ; i < arr.length;i++){
            if(arr[i]!=0){
            temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            j++;
            
            }
        }
        // System.out.println(Arrays.toString(arr));
        for(int i=0;i<arr.length;i++){
        System.out.print(arr[i]);
        }
    }
    
}
