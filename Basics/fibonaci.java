package Basics;
public class fibonaci {
    public static void main(String[] args) {
        int first= 0 , next=1 , previous,i;
        for(i=1;i<=50;i++){
            System.out.println(first);
            previous = first + next;
            first =next;
            next = previous;
            
        }
    }
}
