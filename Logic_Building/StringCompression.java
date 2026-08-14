/*
SMS Compression
to save netwrok data,compress the messahe-replace consecutive repeadted characters with the character followed by its couny
ex="aaabbcc" =>"a3b2c2"
edge case:if the compressed String becomes longer than the original , keep the orignal -this is the hidden test case
 */
package Logic_Building;

public class StringCompression {
    public static void main(String[] args) {
        String str="aaabbcc";
        String res="";
        int count=1;
        for(int i=0;i<str.length()-1;i++){
            if(str.charAt(i)==str.charAt(i+1)){
                count++;
            }
            else {
                res=res+str.charAt(i)+count;
                count=1;
            }
        }
        res = res + str.charAt(str.length() - 1) + count;
        System.out.println(res);
        if(res.length()>str.length()){
        System.out.println("Printing the original coz res length is greater"+str);

        }
    }   
}
