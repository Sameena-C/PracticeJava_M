package javacodepractice;
class Google
{
    Google()
    {
        System.out.println("Const 1");
    }
}
public class Prac52 extends Google{
    Prac52()
    {
        super();
        System.out.println("Const 2");
    }

    static void main(String[] args) {
        new Prac52();
    }
}
