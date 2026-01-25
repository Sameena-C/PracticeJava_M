package javacodepractice;

public class Prac55 {
    Prac55()
    {
        this("abc", true);
        System.out.println("1");
    }
    Prac55(int a)
    {
        System.out.println("2");
    }
    Prac55(String str, boolean b)
    {
        this(101);
        System.out.println("3");
    }

    static void main(String[] args) {
        new Prac55();
        System.out.println("Main method");
    }
}
