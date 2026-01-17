package javacodepractice;

public class Prac28 {
    Prac28()
    {
        System.out.println("Constructor");
    }
    Prac28(int a)
    {
        System.out.println("Para Const");
    }
    static void add()
    {
        System.out.println("Non Para static");
    }
    static void adding(int b)
    {
        System.out.println("Para static");
    }
    void sub()
    {
        System.out.println("Non Para Non static");
    }
    void sub(boolean b)
    {
        System.out.println("Para Non static");
    }

    static void main() {
        new Prac28();
        new Prac28(18);
        add();
        adding(20);
        Prac28 p1=new Prac28();
        p1.sub();
        p1.sub(true);
    }
}
