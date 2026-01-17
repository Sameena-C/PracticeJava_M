package javacodepractice;

public class Prac31 {
    int a=10;
    static double b=20;

    static void main(String[] args) {
        b=10;
        System.out.println(b);
        Prac31 p1=new Prac31();
        System.out.println(p1.a);
        p1.a=100;
        System.out.println(p1.a);
    }
}
