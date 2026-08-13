package DSA;

import java.util.SortedMap;

class Mmain{
    public void sortSelect(int a[]){
        int i,j;
        for(i=0;i<a.length-1;i++){
            for(j=0;j<a.length-1;j++){
                if(a[j]>a[j+1]){
                    int temp=a[j];
                    a[j]=a[j+1];
                    a[j+1]=temp;
                }
            }

        }
        System.out.println("Sorted Array !!!!");
        for(i=0 ;i<a.length;i++){
            System.out.println(a[i]);
        }
    }
}
public class SelectionSortingg {
    public static void main(String[] args) {
        int a[]={12,2,3,23,56,33,78,41,1};
        Mmain s = new Mmain();
        s.sortSelect(a);
    }
    

}
