package javacodepractice;

public class Prac83 {
    static void main(String[] args) {
        int age[]={34, 23, 35, 43};
        double sum=0;
        for(int i=0; i<=3; i++)
        {
            sum=sum+age[i];
        }
        System.out.println("Sum "+sum);
        double avg=sum/age.length;
        System.out.println("Average: " +avg);
    }
}
