package SerchingSorting;

//Same logic for coin change , 
public class Countways {
    static int get(int n){
        if(n==0){
            return 1;
            
        }if(n<0){
            return 0;
        }
        int output=get(n-1)+get(n-2);
        System.out.print(" "+output+" ");
        return output ;//Recursion
    }
    public static void main(String[] args) {
        int result=Countways.get(4);
        System.out.println("Final ways are"+result);
    }
}
