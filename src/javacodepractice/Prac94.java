package javacodepractice;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;

public class Prac94 {
    static void main(String[] args) {
        List l1=new ArrayList();
        l1.add("horse");
        l1.add(78);
        l1.add('s');
        l1.add(true);
        System.out.println(l1);

        Iterator i1=l1.iterator();
        while (i1.hasNext())
        {
            System.out.println(i1.next());
        }

        ListIterator l2= l1.listIterator();
        while (l2.hasNext())
        {
            System.out.println(l2.next());
        }
        while (l2.hasPrevious())
        {
            System.out.println(l2.previous());
        }


    }
}
