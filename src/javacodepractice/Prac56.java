package javacodepractice;

public class Prac56 {
    Prac56(int a)
    {
        this(false, 'd');
        System.out.println("Const 1");
    }
    Prac56(String s)
    {
        this(10);
        System.out.println(s);
    }
    Prac56(boolean b, char c)
    {
        System.out.println(c);
        System.out.println(b);
    }

    static void main(String[] args) {
        new Prac56("ABC");
    }
}
