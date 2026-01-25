package javacodepractice;
interface A
{
    void abc();
    void def();
}
interface B
{
    void ghi();
    void jkl();
}
public class Prac70 implements A, B {
    @Override
    public void abc() {
        System.out.println("abc");
    }

    @Override
    public void def() {
        System.out.println("def");

    }

    @Override
    public void ghi() {
        System.out.println("ghi");
    }

    @Override
    public void jkl() {
        System.out.println("jkl");
    }

    static void main(String[] args) {
        Prac70 p=new Prac70();
        p.abc();
        p.def();
        p.ghi();
        p.jkl();
    }
}
