package javacodepractice;

public class Prac51_2 extends Prac51{
    void search()
    {
        System.out.println("Search the Product");
    }
    static void add()
    {
        System.out.println("Add cart");
    }
    void pay()
    {
        System.out.println("Paid with CC");
    }

    static void main(String[] args) {
        cred("abc@gmail.com", "fgdy21");
        Prac51_2 p2=new Prac51_2();
        p2.search();
        add();
        p2.pay();
        p2.logout(false);

    }
}
