package javacodepractice;

public class Prac29 {
    static void rose()
    {
        System.out.println("1");
    }
    static void rose(char c)
    {
        System.out.println("2");
    }
    void lily()
    {
        System.out.println("N1");
    }
    void lily(int a)
    {
        System.out.println("N2");
    }

    static void main() {
        rose();
        rose('M');
        Prac29 p=new Prac29();
        p.lily();
        p.lily(10);
    }
}
