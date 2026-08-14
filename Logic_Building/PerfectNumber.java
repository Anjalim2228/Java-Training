/*
Test Cases
1. 1 is Not a perfect number
2. negative input=>Invalid(Print) */
package Logic_Building;

import java.util.Scanner;

public class PerfectNumber {
    public static void main(String[] args) {
        int num;
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();

        int sum=0;

        if(num<0){
            System.out.println("Invalid number");
        }


        else if(num==1){
            System.out.println("the number not a perfect number");
            return;
        }


        else{
            for(int i=1;i<=num/2;i++){
            if(num%i==0){
                sum=sum+i;
            }
        }
        
        
        if(sum==num){
            System.out.println("Perfect Number");

        }


        else{
            System.out.println("Not a perfect Number");
        }

        
    }
}
}
