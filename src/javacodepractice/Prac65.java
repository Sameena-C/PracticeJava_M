package javacodepractice;
abstract class Google_Auth1
{
    abstract void add();
    abstract void sub();
}

public class Prac65 extends Google_Auth1
{
    static void main(String[] args) {
        Prac65 p=new Prac65();
        p.sub();
        p.add();
    }

    @Override
    void add() {
        System.out.println("add");
    }

    @Override
    void sub() {
        System.out.println("sub");
    }
}
