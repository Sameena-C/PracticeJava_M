package javacodepractice;

public class Prac36 {
    static void main(String[] args) {
        int age=10;
        assert age>=18 : "You age is less than 18, cannot vote";
        System.out.println("You can Vote");
    }
}
