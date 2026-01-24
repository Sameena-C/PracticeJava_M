package javacodepractice;

import java.util.Scanner;

public class Prac45 {
    static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("Enter the choice to launch the browser 1 Chrome" +
                "2 Mozilla 3 Edge 4 IE");
        int a=scanner.nextInt();
        switch (a)
        {
            case 1:
                System.out.println("Chrome browser is launched");
                break;

            case 2:
                System.out.println("Mozilla browser is launched");
                break;

            case 3:
                System.out.println("Edge browser is launched");
                break;

            case 4:
                System.out.println("IE browser is launched");
                break;

            default:
                System.out.println("Invalid Selection Try again!!");

        }
    }
}
