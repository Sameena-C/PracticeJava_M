package javacodepractice;

public class Prac26 {
    void add(int a, int b)
    {
        System.out.println(a+b);
    }
    void sub(int a, int b)
    {
        System.out.println(a-b);
    }
    static void main() {
        Prac26 p=new Prac26();
        p.add(18,20);
        p.sub(28, 7);
    }
}
