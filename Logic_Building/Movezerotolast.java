/*Test cases 
1. what of all array values are zeros
2. what if there is no zero
*/

package Logic_Building ;
import java.util.*;
public class Movezerotolast {
    public static void main(String[] args) {

        
        int temp , j=0,num,count=0,i;

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the size of Array :");
        num = sc.nextInt();
        int arr[] = new int[num];

        if(num==0 && num<0){
            System.out.println("This is an Empy Array");
            return;
        }
        else{
            System.out.println("Enter the values into the array");
            for( i=0;i<num;i++){
               
                arr[i] = sc.nextInt();
                
            }
        }

        for( i=0;i<arr.length-1;i++){
            if(arr[i]==0){
                count++;
            }
        }
        System.out.println("Number of Zeros in array"+count);

        if(count==0){
            System.out.println(arr[i]);
        }
            else{

                 for ( i = 0; i < arr.length; i++) {
                if (arr[i] != 0) {
                    temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                    j++;

                }
            }
            }
                
        for( i=0;i<arr.length;i++){
        System.out.print(arr[i]);
        }
    }
    
}
