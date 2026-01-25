package javacodepractice;

public class Prac60 {
    String name;
    int age;
    double salary;
     void details(String s1, int a1, double d1)
     {
         System.out.println(s1);
         System.out.println(a1);
         System.out.println(d1);
//         this.age=a1;
//         this.name=s1;
//         this.salary=d1;

     }

    static void main(String[] args) {
         Prac60 p=new Prac60();
         p.details("Java", 30, 500000);
        System.out.println(p.name);
        System.out.println(p.age);
        System.out.println(p.salary);

    }
}
