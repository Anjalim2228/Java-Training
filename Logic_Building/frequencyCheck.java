/*
Test Cases
1.  Validation first,logic later
2. this is the test-case handling pattern
 */
package Logic_Building;

public class frequencyCheck {
    public static void main(String[] args) {
        String  a[]={"pen","pen","Book"};
        int j=0;


        for(int i=0;i<a.length;i++){
            for(j=0;j<a[i].length();j++){
                char ch = a[i].charAt(j);
                if(ch>='0' && ch<='9'){
                    System.out.println("Invalid Range");
                    break;
                    
                }
            }
            int peen= a[i].matches("Pen");
            int Book =a[i].matches("Book");

        }

    }
}
