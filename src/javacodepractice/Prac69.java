package javacodepractice;

import pkg.Prac63;

interface GP{
    void add();
    void sub();
}
abstract class P implements GP{
    abstract void mul();
    abstract void div();

}
public class Prac69 extends P{

    @Override
    void mul() {
        System.out.println("a1");
    }

    @Override
    void div() {
        System.out.println("a2");
    }

    @Override
    public void add() {
        System.out.println("i1");
    }

    @Override
    public void sub() {
        System.out.println("i2");
    }

    static void main(String[] args) {
        Prac69 p=new Prac69();
        p.add();
        p.sub();
        p.mul();
        p.div();
    }
}
