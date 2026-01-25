package javacodepractice;

import java.util.Arrays;
import java.util.Scanner;

public class Prac80 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        int age[]=new int[2];
        int age1[]=new int[2];
        for (int i=0; i<2; i++)
        {
            System.out.println("Enter age & age1");
            age[i]=scanner.nextInt();
            age1[i]=scanner.nextInt();
        }
        if(Arrays.equals(age, age1))
        {
            System.out.println("Arrays are equal");
        }
        else {
            System.out.println("Arrays are not equal");
        }
    }
}
