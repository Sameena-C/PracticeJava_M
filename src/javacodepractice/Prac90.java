package javacodepractice;

import java.util.ArrayList;
import java.util.Collection;

public class Prac90 {
    static void main(String[] args) {
        Collection c1=new ArrayList();
        c1.add("kitkat");
        c1.add("fish");
        c1.add(true);
        c1.add(12);
        c1.add(null);
        c1.add(-12.56);
        System.out.println(c1);
        Collection c2=new ArrayList();
        c2.addAll(c1);
        c2.add("lion");
        c2.add(90);
        System.out.println(c2);
    }
}
