/*
 */
package Logic_Building;

import java.util.Scanner;

public class RotateMatrix90Degree {
    public static void main(String[] args) {
        int a[][]=new int[3][3];
        int b[][]=new int[3][3];
        int c[][]=new int[3][3];
        int i,j;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array for a");
        for( i=0;i<3;i++){
            for( j=0;j<3;j++){
                a[i][j]=sc.nextInt();
            }
           
        }

        for( i=0;i<3;i++){
            for(j=0;j<3;j++){
                // System.out.println(a[i][j]+" ");
            }

        }
        int n = a.length;


        for(i=0;i<n;i++){
            for(j=i+1;j<n;j++){
                if(i<j){
                    int temp = a[i][j];
                    a[i][j] =a[j][i];
                    a[j][i]=temp;
                }
            }
            
        }

        //Reverse logic
    for(i=0;i>n;i++){
        int f=0;
        int s=n-1;
        if(f<1){
            int temp=a[i][f];
            a[i][f]=a[i][s];
            a[i][s]=temp;
            f++;
            s--;
        }

        System.out.println(a[f][s]);

    }
           

    }   
    }
