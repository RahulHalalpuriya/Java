import java.util.Scanner;

class Palindrome {
     public static void main(String[] args) {
         Scanner user = new Scanner(System.in);
         System.out.println("enter a number for check palindrome or not");
         int num = user.nextInt();
         boolean isResult = isPalindome(num);
         if (isResult){
             System.out.println(num +" is a palidrome");
         }else {
             System.out.println("this number not palidrome");
         }
     }
     public static boolean isPalindome(int num){
         return  num == reverse(num);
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
