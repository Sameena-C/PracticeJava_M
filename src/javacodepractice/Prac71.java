package javacodepractice;

public class Prac71 {
    static void main(String[] args) {
        String a="Java";
        System.out.println(a.length());
        System.out.println(a.toUpperCase());
        System.out.println(a.toLowerCase());
        System.out.println(a.charAt(3));
        System.out.println(a.indexOf('v'));
        System.out.println(a.concat(" Programming!!"));
        System.out.println(a.contains("av"));
        System.out.println(a.equals("Java"));
        System.out.println(a.equalsIgnoreCase("jaVa"));
        System.out.println(a.startsWith("J"));
        System.out.println(a.endsWith("va"));
        System.out.println(a.compareTo("Java"));
        System.out.println(a.matches("J..."));
        System.out.println(a.replace('a', 'o'));
        System.out.println(a.matches("...a"));
        System.out.println(a.lastIndexOf('a'));
        System.out.println(a.repeat(5));
        System.out.println(a.replaceAll("[A-Z]",""));
        System.out.println(a.replaceAll("[a-z]",""));

        String input="Manual Testing";
        System.out.println(input.replace("Manual", "Automation"));

        String str= "         API    Testing    ";
        System.out.println(str.trim());

        System.out.println(a.matches("(.*)v(.*)"));
        System.out.println(a.substring(1));
        System.out.println(input.substring(3, 8));

    }
}
