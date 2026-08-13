package SerchingSorting;

public class TowerofHanoi {
    class Hanoii{
        static void Hanoi(int n ,char A, char B , char C){
            if(n==1){
                System.out.println(A+"->"+C);
                return;
            }
            Hanoi(n-1,A,C,B);

            System.out.println(A+"->"+C);
            Hanoi(n-1,B,A,C);
        }
}
    public static void main(String[] args) {
        Hanoii.Hanoi(3,'A','B','C');
    }
}
