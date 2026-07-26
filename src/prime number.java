import java.util.Scanner;
class PrimeNum{
    public static void main (String []args){
        Scanner user = new Scanner (System.in);
        System.out.println("please, enter a number for check prime or not");
        int num = user.nextInt();
        boolean primeCheck = isPrime(num);
        if(primeCheck){
            System.out.println("its prime ");
        }else{
            System.out.println("this not a prime number");
        }
    }
    public static boolean isPrime(int num){
        int i = 2;
        while(i < num){
            if( num % i == 0){
                return false;
            }
            i++;
        }
        return true;
    }
}