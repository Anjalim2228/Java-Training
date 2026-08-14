/*
Task :
Second Highest Bid
In an auction , find the runner-upbid(second highest) without sorting
Ex=[500,900,900,700]=>700
case Duplicate highest(900,900)->the aswer is 700 , not 900
 */
package Logic_Building;

public class SecondHighestbid {
    public static void main(String[] args) {
        int SL=0 , L=0;

        int a[]={500,900,900,700};

        for(int i=0;i<a.length;i++){
            if(a[i]>L){
                SL=L;
                L=a[i];
            }
            else if(a[i]>SL && a[i]!=L){
                SL=a[i];
            }
        }
        System.out.println(SL);
    }
}
