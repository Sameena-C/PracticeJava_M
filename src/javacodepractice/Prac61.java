package javacodepractice;

public class Prac61 {
    private void add()
    {
        System.out.println("add");
    }
    protected void sub()
    {
        System.out.println("sub");
    }
    public void mul()
    {
        System.out.println("mul");
    }
    void div()
    {
        System.out.println("div");
    }

    static void main(String[] args) {
        Prac61 p=new Prac61();
        p.add();
        p.sub();
        p.mul();
        p.div();
    }
}
