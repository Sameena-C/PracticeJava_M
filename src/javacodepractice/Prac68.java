package javacodepractice;
interface Addition
{
    void add();
}
public class Prac68 implements Addition {
    static void main(String[] args) {

    Prac68 p = new Prac68();
    p.add();
}
    @Override
    public void add() {
        System.out.println("add1");
    }
}
