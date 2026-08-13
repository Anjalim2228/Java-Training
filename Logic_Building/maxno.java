package Logic_Building;

public class maxno {
    public static void main(String[] args) {
        int arr[]={23,45,67,89,11};
        int L=0,i ,SL=0;
        for(i=0;i<arr.length;i++){
            if(arr[i]>L){
                L=arr[i];            
        }
        
    }
    System.out.println("Largest "+L);

    for(i=0;i<arr.length;i++){
            if(arr[i] < L && arr[i] > SL){
                SL=arr[i];            
        }
       
    }
     System.out.println("Second Largest "+SL);

}
}
