package javacodepractice;
class Three
{
    void logout()
    {
        System.out.println("logout");
    }
}
class Two extends Three{
    static void msg()
    {
        System.out.println("Bye");
    }
}
public class Prac50 extends Two {
    void login()
    {
        System.out.println("logged in");
    }

    static void main(String[] args) {
        Prac50 p=new Prac50();
        p.login();
        msg();
        p.logout();
    }
}
