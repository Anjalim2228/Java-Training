package String_Logical_Program;

public class countVowelConsonent {
    public static void main(String[] args) {
        String str="education";
        int vowel=0,consonent=0;

        for(int i=0; i<str.length(); i++){
            char ch = str.charAt(i);
            if(ch>='a' && ch<='z'){
            if(ch=='a' || ch=='e' ||  ch=='i' || ch=='o' || ch=='u') {
                vowel++;
            } 
            else 
                consonent++;
        }
    }   System.out.println("Vowel count is " + vowel);
        System.out.println("Consinent Count is " +consonent);

    }
}
