package Logic_Building;

public class RGBBall {
    public static void main(String[] args) {
        int a[] = {1,2,0,0,0,0,1,2,0,2,2,1,1,0};

        int zero=0;
        int two=2;
        int one = 1,i;

        for(i=0;i<a.length-1;i++){
            if(a[i]==0){
                zero++;
            }
            else if(a[i]==1){
                one++;
            }
            else if(a[i]==2){
                two++;
            }
            while(zero>0){
               a[i]=0;
               zero--;
               i++;

            }
            while (one>1) {
                a[i] = 1;
                one--;
                i++;
            }
            while (two>2) {
                a[i] = 2;
                two--;
                i++;
            }
        }
        System.out.println("Array");
        for(i=0;i<a.length;i++){
            System.out.println(a[i]);
        }
    }  
}
