package javacodepractice;

import java.util.Arrays;

public class Prac86 {
    static void main(String[] args) {
        String input="Java Programming Language";
        String str=input.replaceAll("[a-z ]", "");
        System.out.println(str);

        char []ch=str.toCharArray();
        System.out.println(Arrays.toString(ch));
        for(int i=0; i<ch.length; i++)
        {
            System.out.println(ch[i]);
        }



    }
}
