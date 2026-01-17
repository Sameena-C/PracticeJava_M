package javacodepractice;

public class Prac25 {
    static void add(int a)
    {
        System.out.println("adding");
    }
    static void add(int a, int b)
    {
        System.out.println(a+b);
    }
    static void login(String uname, String pwd)
    {
        System.out.println("login succuessful");
    }

    static void main() {
        login("s@gmail.com", "s@123");
        add(10);
        add(27,89);
    }
}
