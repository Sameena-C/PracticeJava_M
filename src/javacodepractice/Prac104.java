package javacodepractice;

import java.util.HashMap;
import java.util.Map;

public class Prac104 {
    static void main(String[] args) {

        Map<String, String> m1=new HashMap<>();
        m1.put("ABC", "rose");
        m1.put("fruit", "apple");
        m1.put("flower", "lily");
        System.out.println(m1);
        Map<String, String> m2=new HashMap<>();
        m2.putAll(m1);
        System.out.println(m2);

        System.out.println(m2.putIfAbsent("fruit", "mango"));
        m2.putIfAbsent("veg", "onion");
        System.out.println(m2);

        System.out.println(m2.get("veg"));

        System.out.println(m2.containsKey("flower"));
        System.out.println(m2.containsValue("rose"));
        System.out.println(m2.remove("ABC", "rose1"));
        System.out.println(m2.remove("ABC"));
        System.out.println(m2);

        System.out.println(m2.get("fruit"));
        m2.clear();
        System.out.println(m2);
        System.out.println(m2.isEmpty());
        System.out.println(m2.size());
        System.out.println(m2);

    }
}
