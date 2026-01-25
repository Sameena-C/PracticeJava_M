package javacodepractice;

import pkg.Prac63;

abstract class abstraction
{
    abstract void login();
    abstract void logout();
    static void search()
    {
        System.out.println("Search a product");
    }
    void pay()
    {
        System.out.println("Paid");
    }
}
public class Prac66 extends abstraction{
    @Override
    void login() {
        System.out.println("login successful");
    }


    @Override
    void logout() {
        System.out.println("logged out");
    }

    static void main(String[] args) {
        Prac66 p=new Prac66();
        p.login();
        search();
        p.pay();
        p.logout();
    }
}
