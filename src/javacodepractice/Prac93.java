package javacodepractice;

import java.util.ArrayList;
import java.util.List;

public class Prac93 {
    static void main(String[] args) {
        List l1=new ArrayList();
        l1.add("rose");
        l1.add("toy");
        l1.add('u');
        l1.add(false);
        l1.add(null);
        l1.add(-56.78);
        l1.add(null);

        System.out.println(l1);
        List l2=new ArrayList();
        l2.addAll(l1);
        l2.add("mango");
        l2.add(67);
        System.out.println(l2);
        System.out.println(l1.size());
        System.out.println(l2.size());
        System.out.println(l1.contains(false));
        System.out.println(l2.containsAll(l1));
        System.out.println(l2.remove(null));
        System.out.println(l2.removeAll(l1));
        l1.clear();
        System.out.println(l1);
        System.out.println(l1.isEmpty());

        System.out.println(l2.get(0));
        System.out.println(l2.set(1, 56));
        System.out.println(l2);



    }
}
