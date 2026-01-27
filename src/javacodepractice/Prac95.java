package javacodepractice;

import java.util.HashSet;
import java.util.Set;

public class Prac95 {
    static void main(String[] args) {
        Set s1=new HashSet();
        s1.add("rock");
        s1.add(false);
        s1.add(13);
        s1.add(null);
        s1.add(12.34);
        s1.add(null);
        s1.add("rock");
        System.out.println(s1);

        Set s2=new HashSet();
        s2.addAll(s1);
        System.out.println(s2);
        s2.add(true);
        s2.add("water");
        s2.add("sky");
        s2.add("SKY");
        s2.add("Sky");
        System.out.println(s2);
        System.out.println(s2.remove(true));
        System.out.println(s2.contains("water"));
        System.out.println(s2.contains("WATER"));
        System.out.println(s2.containsAll(s1));
        System.out.println(s2.removeAll(s1));
        System.out.println(s2.size());
        s2.clear();
        System.out.println(s2);
        System.out.println(s2.isEmpty());
    }
}
