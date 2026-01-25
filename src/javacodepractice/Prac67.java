package javacodepractice;
interface Methods
{
    void add();
    void sub();
    void mul(int a, int b);
}
public class Prac67 implements Methods{

    @Override
    public void add() {
        System.out.println("add");
    }

    @Override
    public void sub() {
        System.out.println("sub");
    }

    @Override
    public void mul(int a, int b) {
        System.out.println(a*b);
    }

    static void main(String[] args) {
        Prac67 p=new Prac67();
        p.add();
        p.mul(10, 39);
        p.sub();
    }
}
