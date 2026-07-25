import java.util.Scanner;
class FactorialSum {
    public static void main (String []args){
        System.out.println("hii sir !");
        Scanner user= new Scanner (System.in);
        System.out.println("Please, enter a factiorial number : ");
        int num = user.nextInt();
        long callFunc = factorial(num);
        System.out.println( callFunc);
    }
    public static long factorial(int num){
        if(num < 2){
            return 1;
        }
        long fact = 1;
        int i = 2;
        while(i <= num){
           fact *= i;
            i++;
        }
        return fact;
    }
}
