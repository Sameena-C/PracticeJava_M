package javacodepractice;

import java.util.HashMap;
import java.util.Map;

public class Prac103 {
    static void main(String[] args) {
        Map<String, String> m1=new HashMap<>();
        m1.put("ABC", "rose");
        m1.put("fruit", "apple");
        m1.put("flower", "lily");
        System.out.println(m1);

        Map<String, String> m2=new HashMap<>();
        m2.put("ABC", "rose");
        m2.put("fruit", "apple");
        m2.put("flower", "Lily");
        System.out.println(m2);

        if(m1.equals(m2))
        {
            System.out.println("Equals");
        }
        else
        {
            System.out.println("Not Equals");
        }

    }
}
