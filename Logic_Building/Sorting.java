//Reverse array Capgemini==>(2023)
package Logic_Building;

public class Sorting {
    public static void main(String[] args) {
        int i ;
        int arr[]={10,11,12,13,14,15};
        int temp ,j=arr.length-1;
        for( i =0 ; i<arr.length;i++){
                if(i<j){
                
                temp=arr[i];
                arr[i]=arr[j];
                arr[j]=temp;
                i++;
            j--;
            } 
            

         }
       for( i =0;i<arr.length;i++){
            System.out.println(arr[i]);
       }

         
        }
}
