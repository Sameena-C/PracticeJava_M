package javacodepractice;

import java.util.Arrays;

public class Prac84 {
    static void main(String[] args) {
        int input[]={12, 34, 56, 78};
        int output[]=new int[input.length];

        for (int i=0, j=input.length-1; i<=input.length-1; i++,j--)
        {
            output[j]=input[i];
        }
        System.out.println(Arrays.toString(input));
        System.out.println(Arrays.toString(output));

    }
}
