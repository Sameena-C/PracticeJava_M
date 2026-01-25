package javacodepractice;

import java.util.Arrays;

public class Prac82 {
    static int Count_of_Alphabtes=0;
    static int Count_of_Numbers=0;
    static int Count_of_Spaces=0;
    static void main(String[] args) {
        String a="String no. 143";
        char [] c=a.toCharArray();
        System.out.println(Arrays.toString(c));
        for(int i=0; i<c.length; i++) {
            boolean v1 =Character.isAlphabetic(c[i]);
            boolean v2=Character.isWhitespace(c[i]);
            boolean v3=Character.isDigit(c[i]);
            if(v1==true)
            {
                Count_of_Alphabtes++;
            }
            if(v2==true)
            {
                Count_of_Spaces++;
            }
            if(v3==true)
            {
                Count_of_Numbers++;
            }
        }
        System.out.println("Alphabets: "+Count_of_Alphabtes);
        System.out.println("Spaces: "+Count_of_Spaces);
        System.out.println("Numbers: "+Count_of_Numbers);
        int Count_of_Special_Characters=a.length()-(Count_of_Alphabtes+Count_of_Numbers+Count_of_Spaces);
        System.out.println("Special Characters: "+Count_of_Special_Characters);


    }
}
