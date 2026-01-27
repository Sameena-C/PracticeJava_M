package javacodepractice;

import java.util.Enumeration;
import java.util.Iterator;
import java.util.ListIterator;
import java.util.Stack;

public class Prac99 {
    static void main(String[] args) {
        Stack s=new Stack<>();
        s.add("abc");
        s.addElement("www");
        s.addFirst("go");
        s.addLast("toy");
        System.out.println(s);

        Stack s1=new Stack<>();
        s1.addAll(s);
        System.out.println(s1);
        System.out.println(s1.pop());
        System.out.println(s1.peek());
        System.out.println(s1.push("xyz"));
        System.out.println(s1);
        s1.clear();
        System.out.println(s1.isEmpty());
        System.out.println(s1.capacity());
        System.out.println(s1.size());

        Iterator i=s.iterator();
        while (i.hasNext())
        {
            System.out.println(i.next());
        }
        System.out.println("******************************************");

        ListIterator l=s.listIterator();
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

        Enumeration e=s.elements();
        while (e.hasMoreElements())
        {
            System.out.println(e.nextElement());
        }

    }
}
