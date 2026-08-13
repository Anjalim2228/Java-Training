package DSA;
import java.util.Scanner;

class Test{
    public void CheckNum(int a[]){
        int i=0,j=0;
        for(i=0;i<a.length-1;i++){
            for(j=0;j<a.length-1;j++){
                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }

        }

        // while(i>j){
        //     if(a[i]<a[j]){
        //          int temp=a[i];
        //              a[i]=a[j+1];
        //              a[j+1]=temp;
        //     }
        //     i++;
        //     j++;

        // }
        System.out.println("Sorted Array!!!!");
        for(i=0;i<a.length-1;i++){
            System.out.print(a[i]+" ");
        }
        
    }
}
public class BubbleSort {
    public static void main(String[] args) {
        int a[]={23,2,45,65,34,23,22};
        Test t=new Test();
        t.CheckNum(a);


    }
}
