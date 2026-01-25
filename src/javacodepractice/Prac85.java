package javacodepractice;

import java.util.Arrays;

public class Prac85 {
    static void main(String[] args) {
        int input[]={23, 45, 67, 89};
        int output[]=new int[input.length];
        for(int i=0, j=0; i<input.length; i++, j++)
        {
            output[j]=input[i];
        }
        System.out.println(Arrays.toString(input));
        System.out.println(Arrays.toString(output));
    }
}
