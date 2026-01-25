package javacodepractice;
class p1{
   final void print()
    {
        System.out.println("Class");
    }
}
public class Prac59 extends p1{
    void print(int a)
    {
        System.out.println("Method");
    }

    static void main(String[] args) {
        Prac59 p=new Prac59();
        p.print(12);
        p.print();

    }

}
