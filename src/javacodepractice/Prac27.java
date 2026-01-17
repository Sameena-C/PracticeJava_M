package javacodepractice;

public class Prac27 {
    Prac27()
    {
        System.out.println("Constructor 1");
    }
    Prac27(int a)
    {
        System.out.println("Constructor 2");
    }
    Prac27(double d, boolean b)
    {
        System.out.println("Constructor 3");
    }
    static void main() {
        Prac27 p=new Prac27();
        Prac27 p1=new Prac27(10);
        Prac27 p2=new Prac27(10.2, true);
        new Prac27();
        new Prac27(11);
        new Prac27(13.45, false);
    }
}
