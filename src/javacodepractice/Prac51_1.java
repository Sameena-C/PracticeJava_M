package javacodepractice;

public class Prac51_1 extends Prac51{

    static void search() {
        System.out.println("Search a Product");
    }
    void add()
    {
        System.out.println("Add to cart");
    }
    static void payment(String CC)
    {
        System.out.println("paid");
    }

    static void main(String[] args) {
        Prac51_1 p1=new Prac51_1();
        cred("s@gmail.com", "S@123");
        search();
        p1.add();
        payment("CC");
        p1.logout(true);
    }

}
