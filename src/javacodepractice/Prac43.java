package javacodepractice;

import java.util.Scanner;

public class Prac43 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the base of the triangle");
        double b=scanner.nextDouble();
        System.out.println("Enter the height of the triangle");
        double h=scanner.nextDouble();
        double Area_of_Triangle=0.5*b*h;
        System.out.println("Area of the Triangle: "+Area_of_Triangle);

        System.out.println("Enter the radius of circle");
        double r=scanner.nextDouble();
        double Area_of_Circle=Math.PI*r*r;
        System.out.println("Area of the Circle: "+Area_of_Circle);

        System.out.println("Enter the length of rectangle");
        double l=scanner.nextDouble();
        System.out.println("Enter the width of rectangle");
        double w=scanner.nextDouble();
        double Area_of_rectangle=l*w;
        System.out.println("Area of Rectangle: "+Area_of_rectangle);

        System.out.println("Enter the side of the square");
        double a=scanner.nextDouble();
        double Area_of_Square=a*a;
        System.out.println("Area of the Square: "+Area_of_Square);

    }
}
