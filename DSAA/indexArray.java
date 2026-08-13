package DSAA;
import java.util.*;

class indexArray{
    public static void main(String[] args) {
        int arr[]={1,2,3,4,5,6,7,8,9,10};
        int index=-1;
        int target =10;
        for(int i=0;i<arr.length;i++){
            if(target==arr[i]){
                System.out.println("your target is found at the position :"+i);
            }
        }
    }
}
