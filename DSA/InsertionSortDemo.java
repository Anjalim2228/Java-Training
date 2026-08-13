package DSA;
class Inserstiondemoo{
    public void Testing(int a[]){
        int i;
        for(i=0;i<a.length;i++){
            int temp=a[i];
            int j=i;
            while(j>0 && a[j-1]>temp){
                a[j]=a[j-1];
                j--;
            }
            a[j]=temp;
        }
        System.out.println("Sorted Array!!!!!");
       for(i=0;i<a.length;i++)
       {

        System.out.print(a[i]+" ");
       }
        
    }
}
public class InsertionSortDemo {
    public static void main(String[] args) {
        int a[]={23,45,67,11,22};
        Inserstiondemoo IS = new Inserstiondemoo();
        IS.Testing(a);


    }
}
