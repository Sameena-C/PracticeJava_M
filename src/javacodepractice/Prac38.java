package javacodepractice;

public class Prac38 {
    static void main(String[] args) {
        int a=1;
        switch (a)
        {
            case 1:
                System.out.println("Chrome browser launched");
                //break;
            case 2:
                System.out.println("Edge browser launched");
                //break;
            case 3:
                System.out.println("Mozilla browser launched");
                //break;
            case 4:
                System.out.println("IE browser launched");
              //  break;
            default:
                System.out.println("Selection is incorrect. Try again!!");
                break;
        }
    }
}
