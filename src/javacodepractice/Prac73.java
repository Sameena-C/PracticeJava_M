package javacodepractice;

public class Prac73 {
    static void main(String[] args) {
        String input="radar";
        String output="";

        for (int i=input.length()-1; i>=0; i--)
        {
            output=output+input.charAt(i);
        }
        if(input.equals(output))
        {
            System.out.println("Palindrome");
        }
        else {
            System.out.println("Not a Palindrome");
        }
    }
}
