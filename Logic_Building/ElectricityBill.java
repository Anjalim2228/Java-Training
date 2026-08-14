/*
Test case + problem ststement
Calculate the bill :0-100  =>unit free 
                    101-300 => 3rd
                    above 300 => 5rs
ex = 350 => 0+200*3+50*5;
*/
package Logic_Building;

import java.util.Scanner;

public class ElectricityBill {
    public static void main(String[] args) {
        int Unit,Num ;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        Num= sc.nextInt();

        if(Num>=0 && Num<=100){
            System.out.println("Free");
        }
        else if(Num>=101 && Num<=300){
            
                Unit = (Num-100)* 3;
                System.out.println("Bill is "+Unit+"rs");
        }
        else {
            Unit = 200*3 +(Num -300)*5;
            System.out.println(Unit);
        }
    }
}
