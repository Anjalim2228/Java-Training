package SerchingSorting;

public class CoinChange {
    public class Countways {
    static int get(int a,int b, int c){
        if(a==1){
            return 1;
            
        }if(n<5){
            return 0;
        }
        int output=get(n-1)+get(n-2);
        System.out.print(" "+output+" ");
        return output ; //Recursion
    }
    public static void main(String[] args) {
        int a=1,b=2,c=5;
        int result=Countways.get(a,b,c);
        System.out.println("Final ways are"+result);
    }}
}
