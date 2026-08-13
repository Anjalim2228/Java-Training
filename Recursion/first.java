package Recursion;

public class first {
    

    static void subsequences(String str, String ans, int index) {

        // Base condition
        if (index == str.length()) {
            System.out.println(ans);
            return;
        }

        // Choice 1: Don't include current character
        subsequences(str, ans, index + 1);

        // Choice 2: Include current character
        subsequences(str, ans + str.charAt(index), index + 1);
    }

    public static void main(String[] args) {

        String str = "abc";

        subsequences(str, "", 0);
    }

}
