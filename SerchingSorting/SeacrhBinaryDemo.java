package SerchingSorting;

class Test{
    public void Seacrhdemo(int a[],int target)
    {

        int start=0 , end= a.length-1 ;
        while (start<=end) {
            int mid=(start+end)/2;
            if(a[mid]==target){
                System.out.println("The number is found!!!"+mid);
                break;
            }
            else if(a[mid]<target){
                start=mid+1;

            }
            else{
                end=mid-1;

            }
            
        }
    }
}
public class SeacrhBinaryDemo {
    public static void main(String[] args) {
        int a[]={12,34,56,78,90,92};
        
        Test t = new Test();
        t.Seacrhdemo(a,78);       
    }
}
