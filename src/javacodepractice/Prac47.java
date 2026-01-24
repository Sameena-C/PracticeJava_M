package javacodepractice;
class Parent{
    static void add()
    {
        System.out.println("Addition");
    }
}
public class Prac47 extends Parent {
    static void sub()
    {
        System.out.println("Subtraction");
    }

    static void main(String[] args) {
        sub();
        add();
    }
}
