package DSAA;

import java.util.Scanner;

class Summesion{
        void Add(int i,int sum){
            if(i<1){
                System.out.println(sum);
                return;
            }
            System.out.println(sum);
            Add(i-1,sum+i);
        }
}

class SumofallNumbers{
    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        n=sc.nextInt();
       Summesion S=new Summesion();
       S.Add(1,n);
    }
}