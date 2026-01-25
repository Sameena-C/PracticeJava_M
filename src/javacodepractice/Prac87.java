package javacodepractice;

import java.util.Date;

public class Prac87 {
    static void main(String[] args) {
        Date d1=new Date();
        System.out.println(d1.getTime());

        Date d2=new Date(d1.getTime());
        System.out.println(d2);

        String humantime=d2.toString();
        System.out.println(humantime);

        String month=humantime.substring(4,7);
        System.out.println(month);

        String date=humantime.substring(8, 10);
        System.out.println(date);

        String year=humantime.substring(humantime.length()-4);
        System.out.println(year);

        String format=date.concat(" ").concat(month).concat(" ").concat(year);
        System.out.println(format);

        System.out.println("Present Date: "+format);

        System.out.println("Future Date: ");
        Date d3=new Date(d2.getTime() + (1000*60*60*24*1));
        System.out.println(d3);

        Date d4=new Date(d2.getTime() + (1000*60*60*24*2));
        System.out.println(d4);

        Date d5=new Date(d2.getTime() + (1000*60*60*24*3));
        System.out.println(d5);

        System.out.println("Past Date: ");
        Date d6=new Date(d2.getTime() - (1000*60*60*24*1));
        System.out.println(d6);

        Date d7=new Date(d2.getTime() - (1000*60*60*24*2));
        System.out.println(d7);

        Date d8=new Date(d2.getTime() - (1000*60*60*24*3));
        System.out.println(d8);


    }
}
