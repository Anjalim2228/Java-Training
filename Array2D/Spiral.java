import java.util.*;
public class Spiral {
    public static void main(String[] args) {
        int right=2,bottom=2,left=0,top=0,i,j;
        Scanner sc = new Scanner(System.in);

        int a[][]=new int[3][3];
        for( i=0;i<a.length-1;i++){
            for( j=0;j<a.length-1;j++){
                a[i][j]=sc.nextInt();
            }
        }

        while(top<=bottom && left<=right){
            for(right=0;right<=2;i++){
                System.out.print(right);
                for(top=2;top<=0;top--){
                    System.out.print(bottom);
                    for(left=2;left<=0;left--){
                        System.out.print(left);
                        for(bottom=2;bottom<=0;bottom--){
                            System.out.print(bottom);
                        }
                    }

                }
            }
        }
    }
}
