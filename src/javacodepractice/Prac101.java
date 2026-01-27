package javacodepractice;

import java.util.ArrayList;
import java.util.Collections;

public class Prac101 {
    static void main(String[] args) {
        ArrayList<Integer> a1=new ArrayList<Integer>();
        a1.add(-1);
        a1.add(90);
        a1.add(-34);
        a1.add(56);
        System.out.println(a1);
        Collections.sort(a1);
        System.out.println(a1);
    }
}
