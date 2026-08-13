import java.util.Scanner;

public class SearchElement {
    public static void main(String[] args) {
        int a[][]=new int[3][3];
        int i,j;
        int target;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array for a");
        for( i=0;i<3;i++){
            for( j=0;j<3;j++){
                a[i][j]=sc.nextInt();
            }
        }
        System.out.println("Enter the Target value : ");
        target =sc.nextInt();

        for( i=0;i<3;i++){
            for( j=0;j<3;j++){
                if(target==a[i][j]){
                    System.out.println("The key is found at "+i);
                    System.out.println("The key is found at "+j);
                }
            }
        }
    }
}
