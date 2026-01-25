package javacodepractice;
class Amzn{
    void ad(int a)
    {
        System.out.println(a);
    }
}
public class Prac58 extends Amzn{
    void ad(int a)
    {
        System.out.println("Method " + a);
        super.ad(19);
    }

    static void main(String[] args) {
        Prac58 p=new Prac58();
        p.ad(101);
    }

}
