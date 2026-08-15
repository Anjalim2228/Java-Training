package Mine;

import java.util.Scanner;

class Printt{
    public void SumPrint(int i , int sum){
        if(i<1){
            System.out.println(sum);
            return;
        }

        SumPrint(i-1, sum+i);
    }
}
public class PrintSum {
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();
        Printt P = new Printt();
        P.SumPrint(n,0);
    }
}
