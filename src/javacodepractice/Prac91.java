package javacodepractice;

import java.util.ArrayList;
import java.util.Collection;

public class Prac91 {
    static void main(String[] args) {
        Collection c1=new ArrayList();
        c1.add("Parrot");
        c1.add("Ant");
        c1.add(null);
        c1.add(true);
        c1.add(90);
        c1.add('r');
        c1.add(null);
        c1.add("Ant");
        System.out.println(c1);

        Collection c2=new ArrayList();
        c2.addAll(c1);
        c2.add("rabbit");
        c2.add("abc");
        System.out.println(c2);

        System.out.println(c2.containsAll(c1));
        System.out.println(c2.contains(null));
        System.out.println(c2.size());

        System.out.println(c1.size());
        System.out.println(c1.remove(null));
        System.out.println(c1);
      //  System.out.println(c2.removeAll(c1));
        c1.clear();
        System.out.println(c1);
        System.out.println(c1.isEmpty());
        System.out.println(c2.size());





    }
}
