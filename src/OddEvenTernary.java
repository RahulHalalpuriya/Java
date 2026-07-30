import java.util.Scanner;

class  OddEvenTernary {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);
        System.out.println("enter a number for check even or odd ");
        int num = user.nextInt();
        String result = num % 2 == 0 ? "even" : "odd";
        System.out.println("your number is : " + result);
    }
}