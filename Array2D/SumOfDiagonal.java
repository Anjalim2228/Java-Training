import java.util.Scanner;

public class SumOfDiagonal {
    public static void main(String[] args) {
        int a[][]=new int[3][3];
        int b[][]=new int[3][3];
        int i,j,primary=0,secondary=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array for a");
        for( i=0;i<3;i++){
            for( j=0;j<3;j++){
                a[i][j]=sc.nextInt();
            }
        }


        // int primary =0 
        // primary = primary + a[i][i];

        // secon=0

        // secon = sec+a[2-i];
        for(i=0;i<3;i++){
                primary = primary + a[i][i];
                secondary=secondary + a[i][3-1-i];
        
        }
        System.out.println("Sum of diagonal "+primary);
        System.out.println("sum of second diagonal is "+secondary);


    }
}
