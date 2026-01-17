package javacodepractice;

public class Prac34 {
    static void main(String[] args) {
        System.out.println(Math.addExact(10, 20));
        System.out.println(Math.addExact(1234567l, 652138719l));

        System.out.println(Math.subtractExact(200, 100));
        System.out.println(Math.subtractExact(1111111111111111l, 22222222222222222l));

        System.out.println(Math.multiplyExact(19, 6));
        System.out.println(Math.multiplyExact(425436546l, 56467858l));
        System.out.println(Math.multiplyExact(6758768l, 10));

        System.out.println(Math.max(10, 29));
        System.out.println(Math.max(7657l, 8979l));
        System.out.println(Math.max(23.4f, -34.67f));
        System.out.println(Math.max(3424l, 786980l));

        System.out.println(Math.min(10, 29));
        System.out.println(Math.min(7657l, 8979l));
        System.out.println(Math.min(23.4f, -34.67f));
        System.out.println(Math.min(3424l, 786980l));

        System.out.println(Math.abs(-7699990l));
        System.out.println(Math.abs(-23.45f));
        System.out.println(Math.abs(-658768.75869770));
        System.out.println(Math.abs(-90));

        System.out.println(Math.PI);

        System.out.println(Math.random());

    }
}
