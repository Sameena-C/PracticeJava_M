package javacodepractice;

import java.util.Scanner;

public class Prac44 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the sides of the triangle");
        double a=scanner.nextDouble();
        double b=scanner.nextDouble();
        double c=scanner.nextDouble();
        double Circum_Triangle=a+b+c;
        System.out.println("Circumference of the Triangle: "+Circum_Triangle);

        System.out.println("Enter the radius of the circle");
        double r=scanner.nextDouble();
        double Circum_Circle=2*Math.PI*r;
        System.out.println("Circumference of the Circle: "+Circum_Circle);

        System.out.println("Enter the length of the rectangle");
        double l=scanner.nextDouble();
        System.out.println("Enter the width of the rectangle");
        double w=scanner.nextDouble();
        double Circum_Rectangle=2*l + 2*w;
        System.out.println("Circumference of the rectangle: "+Circum_Rectangle);

        System.out.println("Enter the side of the square");
        double A=scanner.nextDouble();
        double Circum_Square=4*A;
        System.out.println("Circumference of the Square: "+Circum_Square);
    }
}
