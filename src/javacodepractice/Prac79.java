package javacodepractice;

import java.util.Arrays;
import java.util.Scanner;

public class Prac79 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int a[]=new int[4];
        for (int i=0; i<=3; i++)
        {
             a[i]=scanner.nextInt();
        }
        System.out.println(Arrays.toString(a));
    }
}
