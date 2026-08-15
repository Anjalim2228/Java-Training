package Mine;

import java.util.Scanner;

class Sume{

    public int Sumesion(int n){
if(n==0){
    return 1;
    
}
else{
    return n * Sumesion(n - 1);
}

}
}

public class Summesion {
    public static void main(String[] args) {
        int num;
        Scanner sc = new Scanner(System.in);
        num = sc.nextInt();

        Sume S = new Sume();
        
        System.out.println(S.Sumesion(num));
    }
}
