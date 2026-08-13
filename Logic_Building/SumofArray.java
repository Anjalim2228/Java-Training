package Logic_Building;

public class SumofArray {
    public static void main(String[] args) {
        int sum=0;
        int arr[]={1,2,3,4,5};
        float avg;
        for(int i = 0 ; i<=arr.length-1;i++){
            sum=sum+arr[i];

        }
        avg=sum/arr.length;
        System.out.println("Avrage is "+avg);

    }
}

