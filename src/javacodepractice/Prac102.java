package javacodepractice;

import java.util.HashMap;
import java.util.Map;

public class Prac102 {
    static void main(String[] args) {
        Map m1=new HashMap();
        m1.put('A', 11);
        m1.put("animal","yak");
        m1.put(true, "A123");
        m1.put(false, null);
        System.out.println(m1);
    }
}
