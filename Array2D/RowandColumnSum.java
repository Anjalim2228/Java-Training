import java.util.Scanner;

public class RowandColumnSum {
    public static void main(String[] args) {
        int i,j;
        int a[][]=new int[2][2];

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array for a");
        for( i=0;i<2;i++){
            for( j=0;j<2;j++){
                a[i][j]=sc.nextInt();
            }
        }
        for(i=0;i<2;i++){
             int sum=0;
            for(j=0;j<2;j++){
              sum= sum + a[i][j]; 
                            
            } 
            System.out.println("Sum of Row is"+sum); 
        }  
        
        for(j=0;j<2;j++){
             int sum=0;
            for(i=0;i<2;i++){
              sum= sum + a[i][j];           
            } 
            System.out.println("Sum of col is"+sum); 
        }  
    }
}
