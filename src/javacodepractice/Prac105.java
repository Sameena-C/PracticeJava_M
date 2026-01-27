package javacodepractice;

import java.util.*;

public class Prac105 {
    static void main(String[] args) {
        Map<String, String> m1 = new HashMap<String, String>();
        m1.put("tree", "coconut");
        m1.put("fruit", "mango");
        m1.put("flower", "rose");
        System.out.println(m1);

        System.out.println(m1.keySet());
        for(String s1: m1.keySet())
        {
            System.out.println(s1);
        }

        System.out.println(m1.values());
        for(String s2: m1.values())
        {
            System.out.println(s2);
        }

        System.out.println(m1.entrySet());
        for(Map.Entry<String, String> s3: m1.entrySet())
        {
            System.out.println(s3);
        }

        Set<Map.Entry<String, String>> s4=m1.entrySet();
        System.out.println(s4);
        Iterator<Map.Entry<String, String>> i=s4.iterator();
        while (i.hasNext())
        {
            System.out.println(i.next());
        }

    }
}
