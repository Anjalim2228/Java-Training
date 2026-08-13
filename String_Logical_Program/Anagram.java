package String_Logical_Program;

public class Anagram {
    public static void main(String[] args) {
        String name = "hie";
        String name1="hei";
        int count=0;

        if(name.length()!=name1.length())
        {
            System.out.println("Not Angram");
        }
        else
        {
            for(int i=0;i<name.length();i++)
            {
                 for(int j=0;j<name1.length();j++)
                 {
                    if(name.charAt(i)==name1.charAt(i))
                    {
                         count++;
                    }
                 }
            }
        }
        if(count==name.length())
        {
            System.out.println("Name is Anagram");
        }

        
    }
}
