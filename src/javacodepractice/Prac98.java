package javacodepractice;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Vector;

public class Prac98 {
    static void main(String[] args) {
        Vector v1=new Vector();
        v1.add("ate");
        v1.add("mate");
        v1.add("late");
        System.out.println(v1);

        Iterator i=v1.iterator();
        while (i.hasNext())
        {
            System.out.println(i.next());
        }
        System.out.println("******************************************");
        ListIterator l=v1.listIterator();
        while (l.hasNext())
        {
            System.out.println(l.next());
        }

        System.out.println("******************************************");
        while (l.hasPrevious())
        {
            System.out.println(l.previous());
        }

        System.out.println("******************************************");

        Enumeration e=v1.elements();
        while (e.hasMoreElements())
        {
            System.out.println(e.nextElement());
        }
    }
}
