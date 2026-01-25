package javacodepractice;
class ABC{
    ABC()
    {
        System.out.println("Const 1");
    }
}
class LMN extends ABC{
    LMN(int a)
    {
        System.out.println("LMN");
    }
}
public class Prac54 extends LMN{
    Prac54()
    {
        super(10);
        System.out.println("Const 2");
    }

    static void main(String[] args) {
        new Prac54();
    }
}
