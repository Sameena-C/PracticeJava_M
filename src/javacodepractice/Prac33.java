package javacodepractice;

public class Prac33 {
    final static double a=100;
    final static double b=20;
    static void add()
    {
        System.out.println(a+b);
    }
    static void sub()
    {
        System.out.println(a-b);
    }
    static void mul()
    {
        System.out.println(a*b);
    }
    static void div()
    {
        System.out.println(a/b);
    }
    static void mod()
    {
        System.out.println(a%b);
    }

    static void main(String[] args) {
        add();
        sub();
        mul();
        div();
        mod();
    }
}
