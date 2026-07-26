import java.util.Scanner;
class ReverseDigit {
    public static void main(String []args){
        Scanner user = new Scanner (System.in);
        System.out.println(" Please, enter a number for reverse digits ");
        int num = user.nextInt();
       int digits = reverse(num);
        System.out.println(digits);
    }
    public static  int reverse(int num){
        int newNum = 0;
        while(num > 0){
             int digit = num % 10;
           newNum=  newNum * 10 + digit;
           num/=10;
        }
        return newNum;
    }
}
