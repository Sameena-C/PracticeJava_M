package javacodepractice;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;

public class Prac92 {
    static void main(String[] args) {
        Collection c1=new ArrayList();
        c1.add("Van");
        c1.add("Orange");
        c1.add(14);
        c1.add(null);
        System.out.println(c1);

        Iterator i= c1.iterator();
        while (i.hasNext())
        {
            System.out.println(i.next());
        }
    }
}
