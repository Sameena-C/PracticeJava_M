package javacodepractice;

public class Prac81 {
    static void main(String[] args) {
        int Given_num=56;
        int input[]={12, 56, 67, 56};
        for (int i=0; i<=3; i++)
        {
            if(Given_num==input[i])
            {
                System.out.println("Number is present in the Array");
                System.out.println("And is at the index: "+i);
            }
        }
    }
}
