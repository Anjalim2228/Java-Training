/*
Test cases and Example
ATM Withdrawal validation
ALLOW Withdrawal only if : amount is a multiple of 100 , balance is sufficient , and minumum Rs.500 remains after withdrawal.
Ex: Balance = 5000 , withdraw = 4600 , Denied(remaining 400<500) */

package Logic_Building;

public class CurrencyNotes {
    public static void main(String[] args) {
        int amount = 3870, count = 0;
        int notes[] = { 500, 200, 100, 50, 20, 10 };

        for (int i = 0; i < notes.length; i++) {
            int n = amount / notes[i];
            if (n > 0) {
                // System.out.println(notes[i]+" ");
                count = count + n;
                amount = amount % notes[i];
            }

        }
        System.out.println("Total notes required for " + count);

    }
}
