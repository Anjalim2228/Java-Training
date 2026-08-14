/*
Duplicate roll no
one roll number was entered twice by mistake in the admission list . find it
Ex=[101,102,103,102,104]->102
 */
package Logic_Building;

public class DuplicateRollNo {
    public static void main(String[] args) {
        int a[]={101,102,103,102,104},temp=0,count=0;

    for(int i=0;i<a.length;i++){
        for(int j=0;j<a.length;j++){
            if(a[i]==a[j]){
                count++;
    System.out.println(a[j]);

            }
        }

    }
    }
    
}
