import java.util.Scanner;

public class SymetricMatrix {
    public static void main(String[] args) {
        int i,j;
        int a[][]=new int[3][3];

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Array for a");

        for( i=0;i<a.length-1;i++){
            for( j=0;j<a.length-1;j++){
                a[i][j]=sc.nextInt();
            }
        }
        
        boolean x=true;


        for(j=0;j<a.length;j++)
        {
            for(i=0;i<a.length;i++)
            {
                 if(a[i][j]!=a[i][j])
                 {
                        x=false;
                 }
            }
        }


        //     for( i=0;i<a.length-1;i++){
        //     for(j=0;j<a.length-1;j++){
        //       System.out.println(a[j][i]+" ");
        //     }
        //     System.out.println("\n");
            
        //     if(a[i][j]==a[j][i]){
        //     System.out.println("Symetric");
        //  }
        //  else{
        //     System.out.println("Not symetric");
        //  } 
        // }   
         
    }
}
