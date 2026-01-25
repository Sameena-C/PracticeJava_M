package javacodepractice;
class Google_A{
    void add()
    {
        System.out.println("Add 1");
    }
}
public class Prac57 extends Google_A{
    void add()
    {
        //super.add();
        System.out.println("Add 2");
        super.add();
    }

    static void main(String[] args) {
        Prac57 p=new Prac57();
        p.add();
    }
}
