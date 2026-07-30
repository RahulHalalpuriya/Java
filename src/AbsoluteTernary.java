import java.util.Scanner;
class AbsoluteTernary {
    public static void main(String[] args) {
        Scanner user = new Scanner(System.in);
        System.out.println("Please enter your number");
        int num = user.nextInt();
        int result = num > 0 ? num : -num;
        System.out.println("absolute value is : " + result);
    }
}
