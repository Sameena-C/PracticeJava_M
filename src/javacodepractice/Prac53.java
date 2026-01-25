package javacodepractice;
class Google_Auth
{
    Google_Auth(int a)
    {
        super();
        System.out.println("Const 1");
    }
}
public class Prac53 extends Google_Auth {
    Prac53()
    {
        super(10);
        System.out.println("ABC");
    }

    static void main(String[] args) {
        new Prac53();
    }
}
