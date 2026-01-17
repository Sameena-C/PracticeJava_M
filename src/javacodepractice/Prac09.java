package javacodepractice;

public class Prac09 {
    static void main() {
        char gender = 'F';
        int age=18;
        if(gender=='M' && age>5 && age<12)
        {
            System.out.println("Half Ticket");
        } else if (gender == 'M' && age>=12 && age<=59) {
            System.out.println("Full Ticket");
        } else if (gender=='M' && age>59) {
            System.out.println("Senior Citizen Ticket");
        }
        else {
            System.out.println("No Ticket");
        }
    }
}
