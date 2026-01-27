package javacodepractice;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

public class Prac96 {
    static void main(String[] args) {
        Set s1= new HashSet();
        s1.add("Apple");
        s1.add("Mango");
        s1.add("Kiwi");
        System.out.println(s1);

        Iterator i= s1.iterator();
        while (i.hasNext())
        {
            System.out.println(i.next());
        }
    }
}
