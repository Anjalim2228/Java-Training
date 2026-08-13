package Basics;
// import java.util.*;
class Logic{
    public static void main(String args[]){
        // int fact = 1 , n = 5 ,i;
        // for(i=1;i<=n;i++){
        //     fact=fact*i;
        // }
        // System.out.println("Factorial is : "+fact);
        int fact = 1 , n = 5 ,i;
        for(i=n;i>=1;i--){
            fact=fact*i;
        }
        System.out.println("Factorial is : "+fact);
    }
}