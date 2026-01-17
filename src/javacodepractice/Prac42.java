package javacodepractice;

import java.util.Scanner;

public class Prac42 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        double d1=scanner.nextDouble();
        double d2=scanner.nextDouble();
        double add=d1+d2;
        double sub=d1-d2;
        double mul=d1*d2;
        double div=d1/d2;
        double mod=d1%d2;
        System.out.println(add);
        System.out.println(sub);
        System.out.println(mul);
        System.out.println(div);
        System.out.println(mod);

    }
}
