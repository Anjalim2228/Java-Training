/*
Automorphic Number
Check whether the square of the number ends with the number itself
ex: 76=>76^2=5776
Edge case=> Compare the last digit according to the digit-count of the number - use modulo */
package Logic_Building;

import java.util.Scanner;

public class AutoMorphicNo {
    public static void main(String[] args) {
        int num,ans,rem1,rem2;
        Scanner sc = new Scanner(System.in);
        num=sc.nextInt();

        ans=num*num;

        rem1=num%10;
        rem2=ans%10;

        if(rem1==rem2){
            System.out.println("Automorphic Number ");
        }
        else{
            System.out.println("Not a Automorphic Number");
        }
    }
}
