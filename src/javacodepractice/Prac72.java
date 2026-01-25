package javacodepractice;

public class Prac72 {
    static void main(String[] args) {
        String input="Testing";
        String output="";

        for(int i=input.length()-1; i>=0; i--)
        {
            output=output+input.charAt(i);
        }
        System.out.println("Given String: "+input);
        System.out.println("Reverse String: "+output);
    }
}
