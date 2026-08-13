package Mine.DSA;

public class ReverseArray {
    public static void main(String[] args) {
        int arr[]={6,11,7,4,8,9};
        int start=0 , end=arr.length-1;
        while(start<end){
            int temp =arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
            start++;
            end--;
        } 
        for(int i =0;i<=arr.length-1;i++){
            System.out.print(arr[i]+" ");
        }
        

    }
}
