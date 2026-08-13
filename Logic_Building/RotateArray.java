package Logic_Building;

public class RotateArray {
    public static void main(String[] args) {
        int k=2;
        int arr[] = {1,2,3,4,5};
        int i=0;
        int j =arr.length-1;
        while(i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        i=0;
        j=k;
        while(i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j] = temp;
            i++;
            j--;
        }
        i=k+1;
        j = arr.length-1;

        while(i<j){
            int temp = arr[i];
            arr[i]=arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        for( i = 0; i<arr.length;i++){
            System.out.println(arr[i]);
        }
    }
}
