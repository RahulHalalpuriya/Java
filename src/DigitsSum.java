import java.util.Scanner;
class DigitsSum {
    public static void main (String[]args){
        System.out.println("hii sir !");
        Scanner user = new Scanner (System.in);
        System.out.println("Enter a num for sum of digits");
        int num = user.nextInt();
        int callFnc = sumOfDigits(num);
        System.out.println(callFnc);
    }
    public static int sumOfDigits(int num){
        int sum = 0;
        while(num > 0){
            sum += num % 10;
            num /= 10;
        }
        return sum;
    }
}
