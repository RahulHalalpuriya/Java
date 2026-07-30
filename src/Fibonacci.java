import java.util.Scanner;

class Fibonacci {
   public static void main(String[] args) {
       Scanner user = new Scanner(System.in);
       System.out.println("hii sir !");
       System.out.println("please, enter a number for print fibonacci series: ");
       int num = user.nextInt();
       printFibonacci(num);
   }
   public static void printFibonacci(int num){
       if(num < 0) return;
       System.out.print("0 ");
       if(num == 0)return ;
       System.out.print("1 ");
       int firstNUm = 0, secondNum = 1;
       while( firstNUm + secondNum <= num){
           int thirdNum = firstNUm+ secondNum;
           System.out.print(thirdNum+" ");
           firstNUm = secondNum;
           secondNum = thirdNum;
       }
   }
}