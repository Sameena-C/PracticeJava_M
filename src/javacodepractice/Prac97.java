package javacodepractice;

import java.util.Vector;

public class Prac97 {
    static void main(String[] args) {
        Vector v1=new Vector();
        v1.add("Dove");
        v1.addElement("Lux");
        v1.add(11);
        v1.addElement(12.34);
        v1.add(false);
        v1.add("melon");
        v1.add("melon");
        v1.add(null);
        v1.add(null);
        v1.addFirst(null);
        v1.addLast(12);
        v1.add(0, "abc");
        System.out.println(v1);
        Vector v2=new Vector();
        v2.addAll(v1);

        System.out.println(v2);
        System.out.println(v2.remove("False"));
        System.out.println(v2.containsAll(v1));
        v2.clear();
        System.out.println(v2);
        System.out.println(v2.removeAll(v1));
        System.out.println(v2.capacity());
        System.out.println(v2.isEmpty());
        System.out.println(v1.size());
        System.out.println(v1.capacity());
        System.out.println(v1.contains(null));

    }
}
