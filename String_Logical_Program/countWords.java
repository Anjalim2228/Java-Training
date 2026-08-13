package String_Logical_Program;

public class countWords {
    public static void main(String[] args) {
        String name="I Love Java";
        int count=1;
        for(int i=0;i<name.length();i++){
            if(name.charAt(i)==' '){
                count++;
            }
        }
        System.out.println(count);
    }
}
