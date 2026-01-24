package javacodepractice;

public class Prac49 extends Prac49_1 {
static void login()
{
    System.out.println("login successful");
}
static void logout()
{
    System.out.println("logged out");
}

    static void main(String[] args) {
        login();
        auth();
        payment();
        logout();
    }
}
