package javacodepractice;

public class Prac48 extends Parent1{
    static void mul()
    {
        System.out.println("*");
    }
    static void main(String[] args) {
        add();
        mul();
    }
}

class Parent1{
    static void add()
    {
        System.out.println("Add");
    }
}
