package Logic_Building;

import java.util.Scanner;

public class Palindrom {
    public static void main(String[] args) {
        int ans=0 , rem , num;
        Scanner a = new Scanner(System.in);
        num = a.nextInt();

        int actual = num;

        while(num>0){
            rem = num%10;
            ans = ans * 10 + rem;
            num = num / 10;
        }
         System.out.println(ans);
    }

}
