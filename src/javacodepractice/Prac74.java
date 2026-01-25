package javacodepractice;

import java.util.Scanner;

public class Prac74 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        double sum=0;
        for (int i=0; i<=3; i++)
        {
            double a=scanner.nextDouble();
            sum=sum+a;
        }
        System.out.println("Sum: "+sum);
    }
}
